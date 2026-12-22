package com.example.truthlens.domain.ai

import com.example.truthlens.data.model.*

/**
 * Factual classification required by Truth Lens discernment principles.
 */
enum class FactualityCategory(val label: String, val description: String) {
    FACT("Fact", "Verifiable, empirically or historically documented event, text, or data"),
    INTERPRETATION("Interpretation", "Hermeneutical framework or perspective applied to facts"),
    INFERENCE("Inference", "Logical deduction or conclusion drawn from premises"),
    OPINION("Opinion", "Personal preference, cultural sentiment, or subjective value judgment"),
    UNCERTAINTY("Uncertainty", "Area lacking conclusive historical, textual, or empirical evidence")
}

/**
 * Verification state for citations, authors, and scriptures.
 */
enum class VerificationState(val label: String) {
    VERIFIED("Verified"),
    UNVERIFIED("Unverified"),
    SCRIPTURE_VERIFICATION_REQUIRED("Scripture Verification Required")
}

/**
 * Provenance metadata attached to every AI-assisted operation.
 */
data class AiTransparencyReport(
    val operation: String,
    val model: String = "gemini-3.8-flash",
    val latencyMs: Long = 0,
    val isVerifiedSource: Boolean = true,
    val promptInjectionCheckPassed: Boolean = true,
    val whySummary: String,
    val sources: List<String> = emptyList(),
    val challengePrompt: String = "Test this point against canonical Scripture and historic consensus.",
    val whatRemainsOpen: List<String> = emptyList()
)

// --- 1. EXTRACT CLAIM ---
data class ClaimExtractionResult(
    val mainClaim: String,
    val subclaims: List<String>,
    val assumptions: List<String>,
    val ambiguousTerms: List<String>,
    val evidenceRequests: List<String>,
    val transparency: AiTransparencyReport
)

// --- 2. CLASSIFY CLAIM ---
data class ClaimClassificationResult(
    val theologicalCategory: String, // Christology, Theology Proper, Pneumatology, Bibliology, Soteriology, Eschatology, Ethics, General
    val primaryGenre: String,
    val apparentIntent: String,
    val riskOfHarmOrDistortion: String,
    val transparency: AiTransparencyReport
)

// --- 3. DECOMPOSE CLAIM ---
data class ClaimDecompositionResult(
    val decomposedSubclaims: List<Subclaim>,
    val transparency: AiTransparencyReport
)

// --- 4. ANALYZE TERMS ---
data class TermAnalysisResult(
    val terms: List<TermDefinition>,
    val transparency: AiTransparencyReport
)

// --- 5. ANALYZE SCRIPTURE ---
data class ScriptureAnalysisResult(
    val passages: List<ScriptureEvidence>,
    val verificationStatus: VerificationState,
    val transparency: AiTransparencyReport
)

// --- 6. ANALYZE CONTEXT ---
data class ContextAnalysisResult(
    val hierarchy: ContextHierarchy,
    val evidenceVsInterpretationSummary: String,
    val transparency: AiTransparencyReport
)

// --- 7. ANALYZE WORLDVIEW ---
data class WorldviewAnalysisResult(
    val assumptions: List<WorldviewAssumption>,
    val transparency: AiTransparencyReport
)

// --- 8. ANALYZE ARGUMENT ---
data class ArgumentAnalysisResult(
    val nodes: List<ArgumentNode>,
    val reasoningSummary: String,
    val transparency: AiTransparencyReport
)

// --- 9. STEELMAN ---
data class SteelmanResult(
    val steelman: SteelmanCase,
    val transparency: AiTransparencyReport
)

// --- 10. COUNTERCASE ---
data class CountercaseResult(
    val countercase: Countercase,
    val transparency: AiTransparencyReport
)

// --- 11. BUILD EVIDENCE LEDGER ---
data class EvidenceLedgerEntry(
    val claimPiece: String,
    val textualReference: String,
    val factuality: FactualityCategory,
    val verification: VerificationState,
    val explanation: String
)

data class EvidenceLedgerResult(
    val entries: List<EvidenceLedgerEntry>,
    val totalVerifiedCount: Int,
    val unverifiedCount: Int,
    val transparency: AiTransparencyReport
)

// --- 12. ASSESS ---
data class AssessmentResult(
    val assessment: CurrentAssessment,
    val transparency: AiTransparencyReport
)

// --- 13. REVERSE LENS ---
data class ReverseLensResult(
    val items: List<ReverseLensItem>,
    val transparency: AiTransparencyReport
)

// --- 14. CHALLENGE ASSESSMENT ---
data class ChallengeAssessmentResult(
    val updatedAssessment: CurrentAssessment,
    val challengeRecord: AssessmentChallenge,
    val transparency: AiTransparencyReport
)

// --- 15. GENERATE BEREAN CHALLENGE ---
data class BereanChallengeResult(
    val challenge: BereanChallenge,
    val transparency: AiTransparencyReport
)

// --- 16. EVALUATE TEACH BACK ---
data class TeachBackEvaluationResult(
    val feedback: TeachBackFeedback,
    val transparency: AiTransparencyReport
)
