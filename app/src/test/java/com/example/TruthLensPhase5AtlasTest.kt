package com.example

import com.example.truthlens.TruthLensViewModel
import com.example.truthlens.data.model.*
import com.example.truthlens.data.repository.AtlasRepository
import com.example.truthlens.data.repository.BereanRepository
import com.example.truthlens.data.repository.InvestigationRepository
import com.example.truthlens.domain.ai.AiServiceCoordinator
import com.example.truthlens.domain.ai.OfflineVerifiedAiService
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class TruthLensPhase5AtlasTest {

    private lateinit var atlasRepo: AtlasRepository
    private lateinit var viewModel: TruthLensViewModel

    @Before
    fun setUp() {
        atlasRepo = AtlasRepository()
        viewModel = TruthLensViewModel(
            investigationRepo = InvestigationRepository(),
            bereanRepo = BereanRepository(),
            atlasRepo = atlasRepo,
            aiCoordinator = AiServiceCoordinator(offlineService = OfflineVerifiedAiService())
        )
    }

    @Test
    fun testAllTwelveRegionConceptsPresent() {
        val nodes = atlasRepo.nodes.value
        val nodeNames = nodes.map { it.name.lowercase() }

        // Initial Region: GOD • CHRIST • CONSCIOUSNESS
        assertTrue("Must contain God", nodeNames.any { it == "god" })
        assertTrue("Must contain Yahweh", nodeNames.any { it == "yahweh" })
        assertTrue("Must contain Jesus", nodeNames.any { it.contains("jesus") })
        assertTrue("Must contain Christ", nodeNames.any { it.contains("christ") && !it.contains("consciousness") })
        assertTrue("Must contain Trinity", nodeNames.any { it == "trinity" })
        assertTrue("Must contain Incarnation", nodeNames.any { it == "incarnation" })
        assertTrue("Must contain Salvation", nodeNames.any { it == "salvation" })
        assertTrue("Must contain Consciousness", nodeNames.any { it == "consciousness" })
        assertTrue("Must contain Christ Consciousness", nodeNames.any { it.contains("christ consciousness") })
        assertTrue("Must contain Gnosticism", nodeNames.any { it == "gnosticism" })
        assertTrue("Must contain New Age", nodeNames.any { it.contains("new age") })
        assertTrue("Must contain Christian Mysticism", nodeNames.any { it.contains("christian mysticism") })
        assertEquals(12, nodes.size)
    }

    @Test
    fun testAllEightGraphRelationshipTypesUsed() {
        val nodes = atlasRepo.nodes.value
        val allRelations = nodes.flatMap { it.relationships }.map { it.relationType }.toSet()

        assertTrue(allRelations.contains(RelationType.RELATED_TO))
        assertTrue(allRelations.contains(RelationType.CONTRASTS_WITH))
        assertTrue(allRelations.contains(RelationType.CONCEPTUALLY_RESEMBLES))
        assertTrue(allRelations.contains(RelationType.HISTORICALLY_INFLUENCED) || allRelations.contains(RelationType.HISTORICALLY_INFLUENCED_BY))
        assertTrue(allRelations.contains(RelationType.DISPUTED_CONNECTION))
        assertTrue(allRelations.contains(RelationType.INTERPRETED_AS))
        assertTrue(allRelations.contains(RelationType.REACTS_AGAINST))
        assertTrue(allRelations.contains(RelationType.DEVELOPS_FROM))
    }

    @Test
    fun testProximityIsNotProofPrincipleEnforced() {
        val ccNode = atlasRepo.getNodeById("node-christ-consciousness")
        assertNotNull(ccNode)

        // Relationship between Christ Consciousness and Gnosticism must be CONCEPTUALLY_RESEMBLES, NOT direct historical cause
        val gnosticRel = ccNode!!.relationships.find { it.targetNodeId == "node-gnosticism" }
        assertNotNull(gnosticRel)
        assertEquals(RelationType.CONCEPTUALLY_RESEMBLES, gnosticRel!!.relationType)
        assertFalse(gnosticRel.relationType.isHistorical)

        // Trace steps must explicitly differentiate evidence vs inference
        val stage1 = ccNode.traceSteps.find { it.stage == 1 }
        assertNotNull(stage1)
        assertFalse("Stage 1 Gnosticism to 19th c America is NOT a direct documented link", stage1!!.isDocumentedHistoricalLink)
        assertTrue(stage1.evidenceVsInference.contains("INFERENCE", ignoreCase = true) || stage1.evidenceVsInference.contains("RESEMBLANCE", ignoreCase = true))
        assertTrue(stage1.historicalCaveat.contains("Proximity is not proof", ignoreCase = true))
    }

    @Test
    fun testDeepConceptFieldsPopulated() {
        val nodes = atlasRepo.nodes.value
        nodes.forEach { node ->
            assertTrue("${node.name} must have a summary", node.summary.isNotBlank())
            assertTrue("${node.name} must have key terms", node.keyTerms.isNotEmpty())
            assertTrue("${node.name} must have historical background", node.originBackground.isNotBlank())
            assertTrue("${node.name} must have Christian theological context", node.christianTheologicalMeaning.isNotBlank())
            assertTrue("${node.name} must have similarities", node.similarities.isNotEmpty())
            assertTrue("${node.name} must have differences", node.differences.isNotEmpty())
            assertTrue("${node.name} must have sources", node.sources.isNotEmpty())
            assertTrue("${node.name} must have relationships", node.relationships.isNotEmpty())
            assertTrue("${node.name} must have a core claim for investigation", node.coreClaimToInvestigate.isNotBlank())
        }
    }

    @Test
    fun testAtlasSearchAndCategoryFilter() {
        // Search by name
        val resultJesus = atlasRepo.searchNodes("Jesus")
        assertTrue(resultJesus.any { it.name.contains("Jesus") })

        // Search by key term
        val resultGnosis = atlasRepo.searchNodes("Gnosis")
        assertTrue(resultGnosis.any { it.id == "node-gnosticism" })

        // ViewModel search and category filtering
        viewModel.setAtlasSearchQuery("Creator")
        assertEquals("Creator", viewModel.atlasSearchQuery.value)

        viewModel.setAtlasCategoryFilter("Theology Proper")
        assertEquals("Theology Proper", viewModel.selectedAtlasCategoryFilter.value)
    }

    @Test
    fun testSaveToAtlasBookmarkToggle() {
        val targetNodeId = "node-christ-consciousness"
        val initial = atlasRepo.getNodeById(targetNodeId)?.isBookmarked ?: false
        assertFalse(initial)

        viewModel.toggleAtlasBookmark(targetNodeId)
        val afterToggle = atlasRepo.getNodeById(targetNodeId)?.isBookmarked ?: false
        assertTrue(afterToggle)

        viewModel.toggleAtlasBookmark(targetNodeId)
        val afterSecondToggle = atlasRepo.getNodeById(targetNodeId)?.isBookmarked ?: true
        assertFalse(afterSecondToggle)
    }

    @Test
    fun testExamineThisIdeaBridgeToInvestigation() {
        val node = atlasRepo.getNodeById("node-christ-consciousness")!!
        var navigationCalled = false

        viewModel.examineAtlasIdea(node) {
            navigationCalled = true
        }

        assertTrue("Navigation callback must be invoked", navigationCalled)
        val activeInv = viewModel.activeInvestigation.value
        assertNotNull("Investigation must be started", activeInv)
        assertEquals(node.coreClaimToInvestigate, activeInv!!.rawInput)
        assertTrue(activeInv.title.contains("Christ Consciousness") || activeInv.rawInput.contains("Christ Consciousness"))
    }
}
