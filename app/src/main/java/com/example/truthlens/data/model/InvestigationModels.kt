package com.example.truthlens.data.model

enum class EvidenceClassification(val label: String, val description: String) {
    DIRECT("Direct", "Directly addresses the claim"),
    SUPPORTING("Supporting", "Provides meaningful theological or textual support"),
    CONTEXTUAL("Contextual", "Helps establish surrounding meaning or historical context"),
    CHALLENGING("Challenging", "Creates tension or difficulty for the claim"),
    INCONCLUSIVE("Inconclusive", "Relevant to the theme but insufficient to establish a conclusion")
}

enum class AssessmentCategory(val label: String, val description: String) {
    WELL_SUPPORTED("Well-Supported", "Robust textual and contextual evidence aligns with the claim"),
    PLAUSIBLE("Plausible", "A defensible interpretive stance, though other coherent views exist"),
    QUALIFICATION_REQUIRED("Qualification Required", "Contains valid elements but requires significant clarification"),
    WEAKLY_SUPPORTED("Weakly Supported", "Lacks sufficient biblical, contextual, or logical backing"),
    CONTRADICTED("Contradicted", "Explicitly conflicts with central biblical passages or stated facts"),
    UNVERIFIED("Unverified", "Key citations or factual foundations cannot be substantiated"),
    CONTESTED("Contested", "Significant historical and theological disagreement across orthodox traditions")
}

enum class ConfidenceLevel(val label: String) {
    HIGH("High Confidence"),
    MODERATE("Moderate Confidence"),
    LOW("Low Confidence"),
    UNRESOLVED("Unresolved / Open")
}

enum class UserConfidenceStance(val title: String, val nuance: String) {
    I_KNOW("I Know", "Established with high evidentiary certainty"),
    I_THINK("I Think", "Reasoned conclusion based on available evidence"),
    I_SUSPECT("I Suspect", "Tentative impression requiring further examination"),
    I_DONT_KNOW_YET("I Don't Know Yet", "Humbly suspended judgment pending further study")
}

data class Subclaim(
    val id: String,
    val statement: String,
    val isSelected: Boolean = false,
    val rationale: String = ""
)

data class TermDefinition(
    val term: String,
    val originalLanguage: String,
    val possibleMeanings: List<String>,
    val contextualMeaning: String,
    val theologicalUsage: String,
    val whatClaimAppearsToMean: String,
    val interpretationDependency: String = "Conclusions shift significantly depending on which definition is adopted.",
    val uncertainty: String = "Linguistic nuances in ancient historical contexts."
)

data class ScriptureEvidence(
    val id: String,
    val reference: String,
    val translation: String = "ESV",
    val text: String,
    val contextSummary: String,
    val relevance: String,
    val classification: EvidenceClassification,
    val supportRelationship: String = "Directly addresses the core premise",
    val confidence: ConfidenceLevel = ConfidenceLevel.HIGH,
    val verificationStatus: String = "Verified Canonical Text",
    val interpretationNotes: String,
    val isVerified: Boolean = true
)

data class ContextHierarchy(
    val verse: String,
    val paragraph: String,
    val section: String,
    val chapter: String,
    val book: String,
    val canonicalConnections: String,
    val whyContextMatters: String,
    val whatChangesWithContext: String
)

data class WorldviewAssumption(
    val category: String, // God, Scripture, Jesus, Humanity, Sin, Salvation, Knowledge, Reality
    val explicitAssumption: String,
    val inferredAssumption: String,
    val evidence: String,
    val uncertainty: String,
    val tensionWithHistoricFaith: String = "",
    val probingQuestion: String = ""
)

data class ArgumentNode(
    val id: String,
    val stepType: String, // Premise, Assumption, Inference, Conclusion
    val text: String,
    val status: String, // Supported, Unsupported Inference, Ambiguous Premise, Missing Evidence, Requires Qualification, Contradicted by Text
    val explanation: String
)

data class ReverseLensItem(
    val assumptionTested: String,
    val expectedEvidence: String,
    val actualEvidence: String, // Available evidence
    val matchStatus: String // Match, Mismatch, Unknown
)

data class SteelmanCase(
    val strongestCaseSummary: String,
    val keyTexts: List<String>,
    val keyAssumptions: List<String>,
    val bestInterpretation: String,
    val supportingReasoning: String = "Recognizes the genuine pastoral and philosophical difficulties that motivate the position.",
    val unresolvedIssues: List<String> = emptyList(),
    val whatSupportersWouldSay: String = ""
)

data class Countercase(
    val strongestChallengeSummary: String,
    val challengingTexts: List<String>,
    val contraryEvidence: List<String>,
    val alternativeInterpretations: List<String>,
    val difficultPassages: List<String> = emptyList(),
    val unresolvedQuestions: List<String> = emptyList()
)

data class WhatRemainsOpen(
    val unresolvedQuestions: List<String> = emptyList(),
    val evidenceGaps: List<String> = emptyList(),
    val interpretiveDisputes: List<String> = emptyList(),
    val uncertainHistoricalClaims: List<String> = emptyList(),
    val competingExplanations: List<String> = emptyList()
)

data class CurrentAssessment(
    val version: Int = 1,
    val category: AssessmentCategory,
    val biblicalTextualRating: String, // High, Moderate, Limited
    val contextualSupportRating: String,
    val historicalEvidenceRating: String,
    val interpretiveDisagreement: String, // Minimal, Moderate, Substantial
    val confidence: ConfidenceLevel,
    val confidenceExplanation: String,
    val whyExplanation: String = "Evidence demonstrates significant continuity between the covenants despite genuine progressive revelation.",
    val whatWouldChangeAssessment: List<String>,
    val whatRemainsOpen: WhatRemainsOpen = WhatRemainsOpen(),
    val summary: String,
    val timestamp: Long = System.currentTimeMillis()
)

data class AssessmentChallenge(
    val id: String,
    val userSubmissionType: String, // Passage, Argument, Source, Screenshot, Objection, Interpretation
    val content: String,
    val rationale: String,
    val previousVersion: Int,
    val newVersion: Int,
    val whatChangedSummary: String,
    val timestamp: Long = System.currentTimeMillis()
)

data class UserConclusion(
    val conclusionText: String = "",
    val reasons: String = "",
    val confidenceStance: UserConfidenceStance = UserConfidenceStance.I_DONT_KNOW_YET,
    val isSaved: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)

data class Investigation(
    val id: String,
    val title: String,
    val subtitle: String,
    val rawInput: String,
    val sourceMaterialType: String = "User Typed",
    val isFlagshipDemo: Boolean = false,
    val currentStep: Int = 1, // 1 to 14
    val subclaims: List<Subclaim> = emptyList(),
    val selectedSubclaimIndex: Int = 0,
    val hiddenAssumptions: List<String> = emptyList(),
    val requiredDefinitions: List<String> = emptyList(),
    val evidenceNeeded: List<String> = emptyList(),
    val definitions: List<TermDefinition> = emptyList(),
    val scriptureEvidence: List<ScriptureEvidence> = emptyList(),
    val contextHierarchy: ContextHierarchy? = null,
    val worldviewAssumptions: List<WorldviewAssumption> = emptyList(),
    val argumentNodes: List<ArgumentNode> = emptyList(),
    val reverseLensItems: List<ReverseLensItem> = emptyList(),
    val steelman: SteelmanCase? = null,
    val countercase: Countercase? = null,
    val assessments: List<CurrentAssessment> = emptyList(),
    val challenges: List<AssessmentChallenge> = emptyList(),
    val userConclusion: UserConclusion = UserConclusion(),
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) {
    val activeAssessment: CurrentAssessment?
        get() = assessments.lastOrNull()
}
