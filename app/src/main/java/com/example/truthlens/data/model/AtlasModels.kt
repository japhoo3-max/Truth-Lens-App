package com.example.truthlens.data.model

enum class RelationType(val label: String, val isHistorical: Boolean) {
    RELATED_TO("Related To", false),
    CONTRASTS_WITH("Contrasts With", false),
    CONCEPTUALLY_RESEMBLES("Conceptually Resembles", false),
    HISTORICALLY_INFLUENCED("Historically Influenced", true),
    HISTORICALLY_INFLUENCED_BY("Historically Influenced", true),
    DISPUTED_CONNECTION("Disputed Connection", false),
    INTERPRETED_AS("Interpreted As", false),
    REACTS_AGAINST("Reacts Against", true),
    DEVELOPS_FROM("Develops From", true)
}

data class TraceStep(
    val stage: Int,
    val title: String,
    val era: String,
    val description: String,
    val isDocumentedHistoricalLink: Boolean,
    val evidenceVsInference: String = "",
    val historicalCaveat: String = ""
)

data class AtlasRelationship(
    val targetNodeId: String,
    val relationType: RelationType,
    val note: String
)

data class AtlasNode(
    val id: String,
    val name: String,
    val category: String,
    val summary: String,
    val keyTerms: List<String> = emptyList(),
    val originBackground: String,
    val howUsedToday: String,
    val christianTheologicalMeaning: String,
    val similarities: List<String>,
    val differences: List<String>,
    val historicalEvidenceSummary: String,
    val contestedQuestions: List<String>,
    val sources: List<String> = emptyList(),
    val relationships: List<AtlasRelationship> = emptyList(),
    val traceSteps: List<TraceStep> = emptyList(),
    val isBookmarked: Boolean = false,
    val coreClaimToInvestigate: String = "",
    val xPos: Float = 0.5f,
    val yPos: Float = 0.5f
)
