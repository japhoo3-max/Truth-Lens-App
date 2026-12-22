package com.example.truthlens.data.model

enum class BereanLevel(val number: Int, val title: String, val subtitle: String) {
    NOTICE(1, "Notice", "Identify what is actually being claimed"),
    TEST(2, "Test", "Examine evidence and Scripture in context"),
    DISCERN(3, "Discern", "Identify hidden assumptions, worldview, and logic"),
    TEACH(4, "Teach", "Explain your reasoning fairly to someone else"),
    RESEARCH(5, "Research", "Investigate competing interpretations and source validity")
}

enum class ChallengeType(val displayName: String, val focusArea: String) {
    CLAIM_IDENTIFICATION("Claim Identification", "Separating rhetorical packaging from core assertion"),
    SUBCLAIM_DETECTION("Subclaim Detection", "Unpacking compound arguments into individual assertions"),
    AMBIGUOUS_DEFINITIONS("Ambiguous Definitions", "Clarifying terms used in idiosyncratic or shifted senses"),
    SCRIPTURE_CONTEXT("Scripture Context", "Reading verses within paragraph, chapter, and covenantal arc"),
    HIDDEN_ASSUMPTIONS("Hidden Assumptions", "Exposing presuppositions about God, humanity, and revelation"),
    EVIDENCE_EVALUATION("Evidence Evaluation", "Distinguishing direct, supporting, and challenging evidence"),
    ARGUMENT_STRUCTURE("Argument Structure", "Tracing premises to conclusions without logical leaps"),
    COUNTERARGUMENT("Counterargument", "Anticipating the strongest objections to an interpretive stance"),
    STEELMANNING("Steelmanning", "Articulating the opposition's argument in its most persuasive form"),
    CONFIDENCE_CALIBRATION("Confidence Calibration", "Aligning personal certainty to the actual evidentiary weight")
}

enum class UserConfidenceChoice(val label: String, val description: String) {
    I_KNOW("I KNOW", "Firm certainty grounded in explicit, unambiguous evidence"),
    I_THINK("I THINK", "Probable conclusion supported by strong context and consensus"),
    I_SUSPECT("I SUSPECT", "Plausible inference, but with acknowledged alternative readings"),
    I_DONT_KNOW_YET("I DON'T KNOW YET", "Evidence is currently insufficient or ambiguous; suspended judgment")
}

data class DiscernmentSkill(
    val id: String,
    val name: String,
    val description: String,
    val score: Int, // 0 to 100
    val level: Int = 1
)

data class BereanChallenge(
    val id: String,
    val level: BereanLevel,
    val challengeType: ChallengeType = ChallengeType.CLAIM_IDENTIFICATION,
    val title: String,
    val scenario: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val corePrinciple: String,
    val learningObjective: String = "",
    val idealConfidence: UserConfidenceChoice = UserConfidenceChoice.I_THINK,
    val confidenceCalibrationAdvice: String = ""
)

data class TeachBackPrompt(
    val id: String,
    val topic: String,
    val claimToExplain: String,
    val guidance: String
)

data class TeachBackFeedback(
    val score: Int,
    val clarityAssessment: String,
    val evidenceUsage: String,
    val fairnessToOpposition: String,
    val confidenceCalibration: String,
    val distinctionFactVsInterpretation: String = "Distinguishes clearly between biblical text and theological deductions.",
    val encouragement: String
)

data class DailyBerean(
    val id: String,
    val dateString: String,
    val question: String,
    val contextSnippet: String,
    val options: List<String>,
    val correctIndex: Int,
    val discernmentInsight: String,
    val coreRule: String
)

enum class MilestoneType {
    COMPLETED_CHALLENGES,
    SKILL_MILESTONES,
    RESEARCH_MILESTONES,
    TEACH_BACK_COMPLETION
}

data class BereanMilestone(
    val id: String,
    val type: MilestoneType,
    val title: String,
    val description: String,
    val progress: Int,
    val target: Int,
    val isUnlocked: Boolean,
    val badgeIcon: String
)

data class SelfTestRecord(
    val id: String,
    val rawClaim: String,
    val step1ClaimIdentified: String,
    val step2EvidenceExamined: String,
    val step3AssumptionsSpotted: String,
    val step4TeachBackSummary: String,
    val step5ResearchQuestions: String,
    val confidence: UserConfidenceChoice,
    val timestamp: Long = System.currentTimeMillis()
)
