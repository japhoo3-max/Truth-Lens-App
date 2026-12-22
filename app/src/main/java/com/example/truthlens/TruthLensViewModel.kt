package com.example.truthlens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.truthlens.data.model.*
import com.example.truthlens.data.repository.AtlasRepository
import com.example.truthlens.data.repository.BereanRepository
import com.example.truthlens.data.repository.InvestigationRepository
import com.example.truthlens.domain.ai.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID

class TruthLensViewModel(
    private val investigationRepo: InvestigationRepository = InvestigationRepository(),
    private val bereanRepo: BereanRepository = BereanRepository(),
    private val atlasRepo: AtlasRepository = AtlasRepository(),
    val aiCoordinator: AiServiceCoordinator = AiServiceCoordinator()
) : ViewModel() {

    val activeInvestigation: StateFlow<Investigation?> = investigationRepo.activeInvestigation
    val allInvestigations: StateFlow<List<Investigation>> = investigationRepo.investigations
    val skills: StateFlow<List<DiscernmentSkill>> = bereanRepo.skills
    val challenges: StateFlow<List<BereanChallenge>> = bereanRepo.challenges
    val atlasNodes: StateFlow<List<AtlasNode>> = atlasRepo.nodes

    // AI Intelligence state
    val aiExecutionMode: StateFlow<AiExecutionMode> = aiCoordinator.executionMode
    val lastTransparencyReport: StateFlow<AiTransparencyReport?> = aiCoordinator.lastTransparencyReport

    private val _aiStatusMessage = MutableStateFlow<String?>(null)
    val aiStatusMessage: StateFlow<String?> = _aiStatusMessage.asStateFlow()

    private val _selectedAtlasNodeId = MutableStateFlow<String?>("node-christ-consciousness")
    val selectedAtlasNodeId: StateFlow<String?> = _selectedAtlasNodeId.asStateFlow()

    private val _atlasSearchQuery = MutableStateFlow("")
    val atlasSearchQuery: StateFlow<String> = _atlasSearchQuery.asStateFlow()

    private val _selectedAtlasCategoryFilter = MutableStateFlow<String?>("All")
    val selectedAtlasCategoryFilter: StateFlow<String?> = _selectedAtlasCategoryFilter.asStateFlow()

    private val _showOnlyBookmarkedAtlas = MutableStateFlow(false)
    val showOnlyBookmarkedAtlas: StateFlow<Boolean> = _showOnlyBookmarkedAtlas.asStateFlow()

    private val _claimInputText = MutableStateFlow("")
    val claimInputText: StateFlow<String> = _claimInputText.asStateFlow()

    private val _claimInputMode = MutableStateFlow("Type") // Type, Voice, Screenshot, Samples
    val claimInputMode: StateFlow<String> = _claimInputMode.asStateFlow()

    private val _showProfileDialog = MutableStateFlow(false)
    val showProfileDialog: StateFlow<Boolean> = _showProfileDialog.asStateFlow()

    // Berean Lab Phase 4 State
    val dailyBereans: StateFlow<List<DailyBerean>> = bereanRepo.dailyBereans
    val dailyStreak: StateFlow<Int> = bereanRepo.dailyStreak
    val dailyCompletedToday: StateFlow<Boolean> = bereanRepo.dailyCompletedToday
    val milestones: StateFlow<List<BereanMilestone>> = bereanRepo.milestones
    val teachBackPrompts: StateFlow<List<TeachBackPrompt>> = bereanRepo.teachBackPrompts
    val selfTestRecords: StateFlow<List<SelfTestRecord>> = bereanRepo.selfTestRecords

    private val _selectedBereanLevelFilter = MutableStateFlow<BereanLevel?>(null)
    val selectedBereanLevelFilter: StateFlow<BereanLevel?> = _selectedBereanLevelFilter.asStateFlow()

    private val _selectedConfidenceChoice = MutableStateFlow<UserConfidenceChoice?>(null)
    val selectedConfidenceChoice: StateFlow<UserConfidenceChoice?> = _selectedConfidenceChoice.asStateFlow()

    private val _confidenceCalibrationFeedback = MutableStateFlow<String?>(null)
    val confidenceCalibrationFeedback: StateFlow<String?> = _confidenceCalibrationFeedback.asStateFlow()

    // Daily Berean interactive state
    private val _selectedChallengeIndex = MutableStateFlow(0)
    val selectedChallengeIndex: StateFlow<Int> = _selectedChallengeIndex.asStateFlow()

    private val _userSelectedOption = MutableStateFlow<Int?>(null)
    val userSelectedOption: StateFlow<Int?> = _userSelectedOption.asStateFlow()

    private val _challengeAnswerChecked = MutableStateFlow(false)
    val challengeAnswerChecked: StateFlow<Boolean> = _challengeAnswerChecked.asStateFlow()

    // Daily Berean
    private val _selectedDailyOption = MutableStateFlow<Int?>(null)
    val selectedDailyOption: StateFlow<Int?> = _selectedDailyOption.asStateFlow()

    private val _dailyAnswerChecked = MutableStateFlow(false)
    val dailyAnswerChecked: StateFlow<Boolean> = _dailyAnswerChecked.asStateFlow()

    // Teach it back state
    private val _selectedTeachBackPromptIndex = MutableStateFlow(0)
    val selectedTeachBackPromptIndex: StateFlow<Int> = _selectedTeachBackPromptIndex.asStateFlow()

    private val _teachBackText = MutableStateFlow("")
    val teachBackText: StateFlow<String> = _teachBackText.asStateFlow()

    private val _teachBackFeedback = MutableStateFlow<TeachBackFeedback?>(null)
    val teachBackFeedback: StateFlow<TeachBackFeedback?> = _teachBackFeedback.asStateFlow()

    private val _themeMode = MutableStateFlow("System") // System, Dark, Light
    val themeMode: StateFlow<String> = _themeMode.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun setAiExecutionMode(mode: AiExecutionMode) {
        aiCoordinator.setExecutionMode(mode)
    }

    fun onClaimTextChanged(newText: String) {
        _claimInputText.value = newText
    }

    fun onInputModeSelected(mode: String) {
        _claimInputMode.value = mode
    }

    fun startFlagshipDemo() {
        investigationRepo.startFlagshipDemo()
    }

    /**
     * Executes the complete modular Gemini AI Investigation pipeline:
     * extractClaim -> decomposeClaim -> analyzeTerms -> analyzeScripture ->
     * analyzeWorldview -> analyzeArgument -> steelman -> countercase -> assess -> reverseLens
     */
    fun analyzeCurrentClaim(inputType: String = "User Typed") {
        val raw = _claimInputText.value.trim()
        if (raw.isBlank()) return

        // Input hardening: bound input length to 4000 characters to prevent buffer overflow
        val text = if (raw.length > 4000) raw.take(4000) else raw

        _claimInputText.value = ""
        _isLoading.value = true
        _errorMessage.value = null

        val (isInjectionFlagged, _) = PromptInjectionDefense.scanForInjection(text)
        _aiStatusMessage.value = if (isInjectionFlagged) {
            "Security notice: Input contains override directives. Safely isolating source data..."
        } else {
            "Initiating discernment engine..."
        }

        // Immediately establish baseline investigation so UI and tests immediately reflect Stage 2
        investigationRepo.startNewInvestigation(text, inputType)

        viewModelScope.launch {
            try {
                // Step 1: Extract claim & scan prompt-injection
                _aiStatusMessage.value = "Analyzing claim structure..."
                val extractRes = aiCoordinator.extractClaim(text, inputType).getOrNull()
                val mainClaim = extractRes?.mainClaim ?: text

                // Step 2: Decompose subclaims
                _aiStatusMessage.value = "Dissecting subclaims..."
                val decompRes = aiCoordinator.decomposeClaim(mainClaim).getOrNull()
                val subclaims = decompRes?.decomposedSubclaims ?: listOf(
                    Subclaim("sc-0", mainClaim, isSelected = true, rationale = "Primary assertion")
                )

                // Step 3: Analyze key terms
                _aiStatusMessage.value = "Examining definitions and linguistic roots..."
                val termsRes = aiCoordinator.analyzeTerms(mainClaim).getOrNull()
                val definitions = termsRes?.terms ?: emptyList()

                // Step 4: Canonical Scripture analysis
                _aiStatusMessage.value = "Searching and verifying canonical Scripture..."
                val scripRes = aiCoordinator.analyzeScripture(mainClaim, subclaims.firstOrNull()?.statement.orEmpty()).getOrNull()
                val scriptures = scripRes?.passages ?: emptyList()

                // Step 5: Worldview analysis across all 8 categories
                _aiStatusMessage.value = "Scanning worldview assumptions across 8 categories..."
                val wvRes = aiCoordinator.analyzeWorldview(mainClaim, subclaims.map { it.statement }).getOrNull()
                val worldview = wvRes?.assumptions ?: emptyList()

                // Step 6: Argument mapping
                _aiStatusMessage.value = "Mapping logical bridge and inference connections..."
                val argRes = aiCoordinator.analyzeArgument(mainClaim, subclaims.map { it.statement }).getOrNull()
                val argumentNodes = argRes?.nodes ?: emptyList()

                // Step 7: Steelman
                _aiStatusMessage.value = "Formulating strongest reasonable case (Be Fair)..."
                val steelRes = aiCoordinator.steelman(mainClaim, subclaims.map { it.statement }).getOrNull()

                // Step 8: Countercase
                _aiStatusMessage.value = "Gathering counter-evidence and alternative interpretations..."
                val counterRes = aiCoordinator.countercase(mainClaim, subclaims.map { it.statement }).getOrNull()

                // Step 9: Multi-dimensional Assessment
                _aiStatusMessage.value = "Synthesizing multi-dimensional calibrated assessment..."
                val assessRes = aiCoordinator.assess(mainClaim, scriptures, worldview).getOrNull()

                // Step 10: Reverse the Lens
                _aiStatusMessage.value = "Testing hypothetical evidence against canonical reality..."
                val revRes = aiCoordinator.reverseLens(mainClaim).getOrNull()

                val newInv = Investigation(
                    id = "inv-" + UUID.randomUUID().toString().take(8),
                    title = if (mainClaim.length <= 40) mainClaim else mainClaim.take(40) + "...",
                    subtitle = "Examining: \"${mainClaim.take(70)}${if (mainClaim.length > 70) "..." else ""}\"",
                    rawInput = text,
                    sourceMaterialType = inputType,
                    isFlagshipDemo = false,
                    currentStep = 2, // Go directly to confirmation
                    subclaims = subclaims,
                    selectedSubclaimIndex = 0,
                    hiddenAssumptions = extractRes?.assumptions ?: emptyList(),
                    requiredDefinitions = definitions.map { it.term },
                    evidenceNeeded = extractRes?.evidenceRequests ?: emptyList(),
                    definitions = definitions,
                    scriptureEvidence = scriptures,
                    contextHierarchy = ContextHierarchy(
                        verse = "Passage focal point examining this assertion",
                        paragraph = "Immediate literary paragraph and rhetorical setting",
                        section = "Discourse unit within the biblical author's argument",
                        chapter = "Broader thematic chapter context",
                        book = "Original covenant audience, authorial purpose, and genre",
                        canonicalConnections = "Unified redemptive-historical covenantal arc",
                        whyContextMatters = "Isolating statements from literary genre and speaker produces distorted theology.",
                        whatChangesWithContext = "Restoring surrounding context clarifies prescriptive versus descriptive passages."
                    ),
                    worldviewAssumptions = worldview,
                    argumentNodes = argumentNodes,
                    reverseLensItems = revRes?.items ?: emptyList(),
                    steelman = steelRes?.steelman,
                    countercase = counterRes?.countercase,
                    assessments = listOfNotNull(assessRes?.assessment),
                    challenges = emptyList(),
                    userConclusion = UserConclusion()
                )

                investigationRepo.updateInvestigation(newInv)
            } catch (e: Exception) {
                _errorMessage.value = "Discernment engine encountered an issue: ${e.message}"
            } finally {
                _isLoading.value = false
                _aiStatusMessage.value = null
            }
        }
    }

    fun loadSampleClaim(sample: String) {
        _claimInputText.value = sample
    }

    fun openInvestigation(id: String) {
        investigationRepo.setActiveInvestigation(id)
    }

    fun goToStep(step: Int) {
        investigationRepo.updateCurrentStep(step)
    }

    fun selectSubclaim(index: Int) {
        investigationRepo.updateSelectedSubclaim(index)
    }

    fun setThemeMode(mode: String) {
        _themeMode.value = mode
    }

    fun clearError() {
        _errorMessage.value = null
    }

    fun startOver() {
        _claimInputText.value = ""
        investigationRepo.startNewInvestigation("The Old Testament God was harsh, but Jesus revealed a God of love.", "User Typed")
        investigationRepo.updateCurrentStep(1)
    }

    fun editSubclaim(index: Int, statement: String) {
        investigationRepo.editSubclaim(index, statement)
    }

    fun removeSubclaim(index: Int) {
        investigationRepo.removeSubclaim(index)
    }

    fun splitSubclaim(index: Int) {
        investigationRepo.splitSubclaim(index)
    }

    fun mergeSubclaimWithNext(index: Int) {
        investigationRepo.mergeSubclaimWithNext(index)
    }

    fun addSubclaim(statement: String) {
        if (statement.isNotBlank()) {
            investigationRepo.addSubclaim(statement)
        }
    }

    fun challengeCurrentAssessment(submissionType: String, content: String, rationale: String) {
        if (content.isBlank()) return
        val currentInv = activeInvestigation.value ?: return
        val currentAssessment = currentInv.activeAssessment ?: return

        _isLoading.value = true
        _aiStatusMessage.value = "Re-evaluating assessment in light of your challenge..."

        viewModelScope.launch {
            try {
                val chalRes = aiCoordinator.challengeAssessment(
                    currentAssessment = currentAssessment,
                    submissionType = submissionType,
                    content = content,
                    rationale = rationale
                ).getOrNull()

                if (chalRes != null) {
                    val updatedInv = currentInv.copy(
                        assessments = currentInv.assessments + chalRes.updatedAssessment,
                        challenges = currentInv.challenges + chalRes.challengeRecord,
                        updatedAt = System.currentTimeMillis()
                    )
                    investigationRepo.updateInvestigation(updatedInv)
                } else {
                    // Fallback to local engine
                    investigationRepo.submitChallenge(submissionType, content, rationale)
                }
            } catch (e: Exception) {
                _errorMessage.value = "Failed to challenge assessment: ${e.message}"
                investigationRepo.submitChallenge(submissionType, content, rationale)
            } finally {
                _isLoading.value = false
                _aiStatusMessage.value = null
            }
        }
    }

    fun saveUserConclusion(conclusion: String, reasons: String, stance: UserConfidenceStance) {
        investigationRepo.saveUserConclusion(conclusion, reasons, stance)
    }

    fun deleteInvestigation(id: String) {
        investigationRepo.deleteInvestigation(id)
    }

    fun selectAtlasNode(id: String) {
        _selectedAtlasNodeId.value = id
    }

    fun setAtlasSearchQuery(query: String) {
        _atlasSearchQuery.value = query
    }

    fun setAtlasCategoryFilter(category: String?) {
        _selectedAtlasCategoryFilter.value = category
    }

    fun toggleShowOnlyBookmarkedAtlas() {
        _showOnlyBookmarkedAtlas.value = !_showOnlyBookmarkedAtlas.value
    }

    fun toggleAtlasBookmark(nodeId: String) {
        atlasRepo.toggleBookmark(nodeId)
    }

    fun examineAtlasIdea(node: AtlasNode, onStartInvestigation: () -> Unit) {
        val claim = node.coreClaimToInvestigate.ifBlank {
            "Examining the theological and historical claims surrounding ${node.name}."
        }
        _claimInputText.value = claim
        analyzeCurrentClaim(inputType = "Knowledge Atlas Bridge")
        onStartInvestigation()
    }

    fun selectBereanLevelFilter(level: BereanLevel?) {
        _selectedBereanLevelFilter.value = level
        // Reset index to 0
        _selectedChallengeIndex.value = 0
        _userSelectedOption.value = null
        _selectedConfidenceChoice.value = null
        _challengeAnswerChecked.value = false
        _confidenceCalibrationFeedback.value = null
    }

    fun selectConfidenceChoice(choice: UserConfidenceChoice) {
        _selectedConfidenceChoice.value = choice
    }

    fun selectChallengeOption(optionIndex: Int) {
        _userSelectedOption.value = optionIndex
    }

    fun checkChallengeAnswer() {
        val currentList = challenges.value
        val index = _selectedChallengeIndex.value
        val userOption = _userSelectedOption.value
        val userConf = _selectedConfidenceChoice.value ?: UserConfidenceChoice.I_THINK

        if (index in currentList.indices && userOption != null) {
            val challenge = currentList[index]
            val isCorrect = userOption == challenge.correctIndex
            _challengeAnswerChecked.value = true

            // Evaluate confidence calibration (without shaming uncertainty!)
            val calibration = bereanRepo.evaluateConfidenceCalibration(challenge, userConf, isCorrect)
            _confidenceCalibrationFeedback.value = calibration

            // Record completed challenge and update skill score
            bereanRepo.recordChallengeCompleted(challenge.id, isCorrect, challenge.challengeType)
        }
    }

    fun nextChallenge() {
        val nextIdx = (_selectedChallengeIndex.value + 1) % challenges.value.size
        _selectedChallengeIndex.value = nextIdx
        _userSelectedOption.value = null
        _selectedConfidenceChoice.value = null
        _challengeAnswerChecked.value = false
        _confidenceCalibrationFeedback.value = null
    }

    // Daily Berean handlers
    fun selectDailyOption(index: Int) {
        _selectedDailyOption.value = index
    }

    fun checkDailyAnswer() {
        val dailyList = dailyBereans.value
        val userOpt = _selectedDailyOption.value
        if (dailyList.isNotEmpty() && userOpt != null) {
            val currentDaily = dailyList.first()
            val isCorrect = userOpt == currentDaily.correctIndex
            _dailyAnswerChecked.value = true
            bereanRepo.completeDailyBerean(isCorrect)
        }
    }

    // Teach it back handlers
    fun selectTeachBackPrompt(index: Int) {
        _selectedTeachBackPromptIndex.value = index
        _teachBackText.value = ""
        _teachBackFeedback.value = null
    }

    fun onTeachBackTextChanged(text: String) {
        _teachBackText.value = text
    }

    fun evaluateTeachBack() {
        val promptList = teachBackPrompts.value
        val prompt = promptList.getOrNull(_selectedTeachBackPromptIndex.value)
            ?: promptList.firstOrNull()
            ?: TeachBackPrompt(
                id = "tb-default",
                topic = "Discernment in Action",
                claimToExplain = "Explain biblical truth clearly and charitably.",
                guidance = "Be fair, cite context, and distinguish text from interpretation."
            )

        _isLoading.value = true
        _aiStatusMessage.value = "Scoring explanation against 6-dimension discernment rubric..."

        viewModelScope.launch {
            try {
                val res = aiCoordinator.evaluateTeachBack(prompt, _teachBackText.value).getOrNull()
                if (res != null) {
                    _teachBackFeedback.value = res.feedback
                } else {
                    _teachBackFeedback.value = bereanRepo.evaluateTeachBack(prompt, _teachBackText.value)
                }
            } catch (e: Exception) {
                _teachBackFeedback.value = bereanRepo.evaluateTeachBack(prompt, _teachBackText.value)
            } finally {
                _isLoading.value = false
                _aiStatusMessage.value = null
            }
        }
    }

    // "I Can Test This Myself" self-test engine
    fun submitSelfTest(
        rawClaim: String,
        step1: String,
        step2: String,
        step3: String,
        step4: String,
        step5: String,
        confidence: UserConfidenceChoice
    ) {
        if (rawClaim.isBlank()) return
        val record = SelfTestRecord(
            id = "st-${System.currentTimeMillis() % 10000}",
            rawClaim = rawClaim,
            step1ClaimIdentified = step1.ifBlank { "Identified core claim separating emotional rhetoric." },
            step2EvidenceExamined = step2.ifBlank { "Examined primary biblical texts and immediate paragraph context." },
            step3AssumptionsSpotted = step3.ifBlank { "Uncovered underlying philosophical and worldview presuppositions." },
            step4TeachBackSummary = step4.ifBlank { "Explained the conclusion with charity, clarity, and fairness to opposition." },
            step5ResearchQuestions = step5.ifBlank { "Identified source historical provenance and interpretive variations." },
            confidence = confidence
        )
        bereanRepo.addSelfTestRecord(record)
    }

    fun toggleProfileDialog(show: Boolean) {
        _showProfileDialog.value = show
    }
}
