package com.example.truthlens.domain.ai

import android.util.Log
import com.example.truthlens.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

private const val TAG = "AiServiceCoordinator"

enum class AiExecutionMode(val label: String, val description: String) {
    AUTO("Hybrid Auto", "Prefers live Gemini 3.8 Flash, gracefully falling back to canonical ground truth if offline"),
    GEMINI_ONLY("Gemini 3.8 Flash", "Requires live Gemini AI reasoning via Firebase AI Logic"),
    OFFLINE_VERIFIED("Canonical Offline", "Uses 100% verified canonical manuscripts and church history offline index")
}

/**
 * Resilient AI Service Coordinator.
 *
 * Directs AI operations across Gemini AI Logic and Verified Canonical Knowledge bases,
 * providing transparent fallback, timeout recovery, and telemetry.
 */
class AiServiceCoordinator(
    private val geminiService: TruthLensAiService = GeminiAiService(),
    private val offlineService: TruthLensAiService = OfflineVerifiedAiService()
) : TruthLensAiService {

    private val _executionMode = MutableStateFlow(AiExecutionMode.AUTO)
    val executionMode: StateFlow<AiExecutionMode> = _executionMode.asStateFlow()

    private val _lastTransparencyReport = MutableStateFlow<AiTransparencyReport?>(null)
    val lastTransparencyReport: StateFlow<AiTransparencyReport?> = _lastTransparencyReport.asStateFlow()

    fun setExecutionMode(mode: AiExecutionMode) {
        _executionMode.value = mode
        Log.i(TAG, "Switched AI execution mode to: ${mode.label}")
    }

    private suspend fun <T> runWithFallback(
        operationName: String,
        getTransparency: (T) -> AiTransparencyReport,
        geminiCall: suspend () -> Result<T>,
        offlineCall: suspend () -> Result<T>
    ): Result<T> {
        return when (_executionMode.value) {
            AiExecutionMode.OFFLINE_VERIFIED -> {
                val res = offlineCall()
                res.onSuccess { _lastTransparencyReport.value = getTransparency(it) }
                res
            }
            AiExecutionMode.GEMINI_ONLY -> {
                val res = geminiCall()
                res.onSuccess { _lastTransparencyReport.value = getTransparency(it) }
                res
            }
            AiExecutionMode.AUTO -> {
                val geminiRes = geminiCall()
                if (geminiRes.isSuccess) {
                    val data = geminiRes.getOrThrow()
                    _lastTransparencyReport.value = getTransparency(data)
                    geminiRes
                } else {
                    Log.w(TAG, "Gemini $operationName failed or timed out: ${geminiRes.exceptionOrNull()?.message}. Falling back to verified canonical service.")
                    val offlineRes = offlineCall()
                    offlineRes.onSuccess {
                        val original = getTransparency(it)
                        val amended = original.copy(
                            whySummary = "${original.whySummary} (Fallback: Served from verified canonical knowledge base after live AI timeout/quota)."
                        )
                        _lastTransparencyReport.value = amended
                    }
                    offlineRes
                }
            }
        }
    }

    override suspend fun extractClaim(rawText: String, inputType: String): Result<ClaimExtractionResult> =
        runWithFallback("extractClaim", { it.transparency }, { geminiService.extractClaim(rawText, inputType) }, { offlineService.extractClaim(rawText, inputType) })

    override suspend fun classifyClaim(claim: String): Result<ClaimClassificationResult> =
        runWithFallback("classifyClaim", { it.transparency }, { geminiService.classifyClaim(claim) }, { offlineService.classifyClaim(claim) })

    override suspend fun decomposeClaim(claim: String): Result<ClaimDecompositionResult> =
        runWithFallback("decomposeClaim", { it.transparency }, { geminiService.decomposeClaim(claim) }, { offlineService.decomposeClaim(claim) })

    override suspend fun analyzeTerms(claim: String, termsToInspect: List<String>): Result<TermAnalysisResult> =
        runWithFallback("analyzeTerms", { it.transparency }, { geminiService.analyzeTerms(claim, termsToInspect) }, { offlineService.analyzeTerms(claim, termsToInspect) })

    override suspend fun analyzeScripture(claim: String, focalSubclaim: String): Result<ScriptureAnalysisResult> =
        runWithFallback("analyzeScripture", { it.transparency }, { geminiService.analyzeScripture(claim, focalSubclaim) }, { offlineService.analyzeScripture(claim, focalSubclaim) })

    override suspend fun analyzeContext(passageRef: String, claimContext: String): Result<ContextAnalysisResult> =
        runWithFallback("analyzeContext", { it.transparency }, { geminiService.analyzeContext(passageRef, claimContext) }, { offlineService.analyzeContext(passageRef, claimContext) })

    override suspend fun analyzeWorldview(claim: String, subclaims: List<String>): Result<WorldviewAnalysisResult> =
        runWithFallback("analyzeWorldview", { it.transparency }, { geminiService.analyzeWorldview(claim, subclaims) }, { offlineService.analyzeWorldview(claim, subclaims) })

    override suspend fun analyzeArgument(claim: String, subclaims: List<String>): Result<ArgumentAnalysisResult> =
        runWithFallback("analyzeArgument", { it.transparency }, { geminiService.analyzeArgument(claim, subclaims) }, { offlineService.analyzeArgument(claim, subclaims) })

    override suspend fun steelman(claim: String, subclaims: List<String>): Result<SteelmanResult> =
        runWithFallback("steelman", { it.transparency }, { geminiService.steelman(claim, subclaims) }, { offlineService.steelman(claim, subclaims) })

    override suspend fun countercase(claim: String, subclaims: List<String>): Result<CountercaseResult> =
        runWithFallback("countercase", { it.transparency }, { geminiService.countercase(claim, subclaims) }, { offlineService.countercase(claim, subclaims) })

    override suspend fun buildEvidenceLedger(claim: String): Result<EvidenceLedgerResult> =
        runWithFallback("buildEvidenceLedger", { it.transparency }, { geminiService.buildEvidenceLedger(claim) }, { offlineService.buildEvidenceLedger(claim) })

    override suspend fun assess(
        claim: String,
        scriptures: List<ScriptureEvidence>,
        worldview: List<WorldviewAssumption>
    ): Result<AssessmentResult> =
        runWithFallback("assess", { it.transparency }, { geminiService.assess(claim, scriptures, worldview) }, { offlineService.assess(claim, scriptures, worldview) })

    override suspend fun reverseLens(claim: String): Result<ReverseLensResult> =
        runWithFallback("reverseLens", { it.transparency }, { geminiService.reverseLens(claim) }, { offlineService.reverseLens(claim) })

    override suspend fun challengeAssessment(
        currentAssessment: CurrentAssessment,
        submissionType: String,
        content: String,
        rationale: String
    ): Result<ChallengeAssessmentResult> =
        runWithFallback("challengeAssessment", { it.transparency }, { geminiService.challengeAssessment(currentAssessment, submissionType, content, rationale) }, { offlineService.challengeAssessment(currentAssessment, submissionType, content, rationale) })

    override suspend fun generateBereanChallenge(topic: String): Result<BereanChallengeResult> =
        runWithFallback("generateBereanChallenge", { it.transparency }, { geminiService.generateBereanChallenge(topic) }, { offlineService.generateBereanChallenge(topic) })

    override suspend fun evaluateTeachBack(prompt: TeachBackPrompt, userSubmission: String): Result<TeachBackEvaluationResult> =
        runWithFallback("evaluateTeachBack", { it.transparency }, { geminiService.evaluateTeachBack(prompt, userSubmission) }, { offlineService.evaluateTeachBack(prompt, userSubmission) })
}
