package com.example.truthlens.domain.ai

import com.example.truthlens.data.model.*

/**
 * Clean service interface for Truth Lens modular AI operations.
 *
 * Each operation represents an isolated, single-responsibility discernment step,
 * keeping model interactions modular, testable, and transparent.
 */
interface TruthLensAiService {

    // 1. Claim Extraction
    suspend fun extractClaim(rawText: String, inputType: String = "User Typed"): Result<ClaimExtractionResult>

    // 2. Claim Classification
    suspend fun classifyClaim(claim: String): Result<ClaimClassificationResult>

    // 3. Claim Decomposition
    suspend fun decomposeClaim(claim: String): Result<ClaimDecompositionResult>

    // 4. Term Analysis
    suspend fun analyzeTerms(claim: String, termsToInspect: List<String> = emptyList()): Result<TermAnalysisResult>

    // 5. Scripture Analysis
    suspend fun analyzeScripture(claim: String, focalSubclaim: String): Result<ScriptureAnalysisResult>

    // 6. Context Analysis
    suspend fun analyzeContext(passageRef: String, claimContext: String): Result<ContextAnalysisResult>

    // 7. Worldview Analysis
    suspend fun analyzeWorldview(claim: String, subclaims: List<String>): Result<WorldviewAnalysisResult>

    // 8. Argument Analysis
    suspend fun analyzeArgument(claim: String, subclaims: List<String>): Result<ArgumentAnalysisResult>

    // 9. Steelman (Be Fair)
    suspend fun steelman(claim: String, subclaims: List<String>): Result<SteelmanResult>

    // 10. Countercase (Test the Claim)
    suspend fun countercase(claim: String, subclaims: List<String>): Result<CountercaseResult>

    // 11. Build Evidence Ledger
    suspend fun buildEvidenceLedger(claim: String): Result<EvidenceLedgerResult>

    // 12. Assessment Synthesis
    suspend fun assess(claim: String, scriptures: List<ScriptureEvidence>, worldview: List<WorldviewAssumption>): Result<AssessmentResult>

    // 13. Reverse the Lens
    suspend fun reverseLens(claim: String): Result<ReverseLensResult>

    // 14. Challenge the Assessment
    suspend fun challengeAssessment(currentAssessment: CurrentAssessment, submissionType: String, content: String, rationale: String): Result<ChallengeAssessmentResult>

    // 15. Generate Daily Berean Challenge
    suspend fun generateBereanChallenge(topic: String): Result<BereanChallengeResult>

    // 16. Evaluate Teach Back Exercise
    suspend fun evaluateTeachBack(prompt: TeachBackPrompt, userSubmission: String): Result<TeachBackEvaluationResult>
}
