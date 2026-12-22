package com.example

import com.example.truthlens.data.model.EvidenceClassification
import com.example.truthlens.data.model.UserConfidenceStance
import com.example.truthlens.domain.engine.TruthLensEngine
import org.junit.Assert.*
import org.junit.Test

class TruthLensEngineTest {

    @Test
    fun testFlagshipDemoInitialization() {
        val demo = TruthLensEngine.createFlagshipDemoInvestigation()
        assertTrue(demo.isFlagshipDemo)
        assertEquals("Are There Two Gods in the Bible?", demo.title)
        assertTrue(demo.subclaims.isNotEmpty())
        assertTrue(demo.definitions.isNotEmpty())
        assertTrue(demo.scriptureEvidence.isNotEmpty())
        assertNotNull(demo.contextHierarchy)
        assertTrue(demo.worldviewAssumptions.isNotEmpty())
        assertTrue(demo.argumentNodes.isNotEmpty())
        assertNotNull(demo.steelman)
        assertNotNull(demo.countercase)
        assertNotNull(demo.activeAssessment)
    }

    @Test
    fun testAllEightWorldviewCategoriesPresent() {
        val demo = TruthLensEngine.createFlagshipDemoInvestigation()
        val expectedCategories = listOf(
            "God",
            "Scripture",
            "Jesus",
            "Humanity",
            "Sin",
            "Salvation",
            "Knowledge",
            "Reality / Spirituality"
        )
        val actualCategories = demo.worldviewAssumptions.map { it.category }
        assertEquals(8, actualCategories.size)
        expectedCategories.forEach { cat ->
            assertTrue("Expected category $cat to be present", actualCategories.contains(cat))
        }

        // Verify that explicit, inferred, evidence, and uncertainty are non-blank
        demo.worldviewAssumptions.forEach { node ->
            assertTrue("explicitAssumption should not be blank for ${node.category}", node.explicitAssumption.isNotBlank())
            assertTrue("inferredAssumption should not be blank for ${node.category}", node.inferredAssumption.isNotBlank())
            assertTrue("evidence should not be blank for ${node.category}", node.evidence.isNotBlank())
            assertTrue("uncertainty should not be blank for ${node.category}", node.uncertainty.isNotBlank())
        }
    }

    @Test
    fun testDefinitionsHaveInterpretationDependencyAndUncertainty() {
        val demo = TruthLensEngine.createFlagshipDemoInvestigation()
        demo.definitions.forEach { def ->
            assertTrue("interpretationDependency should not be blank for ${def.term}", def.interpretationDependency.isNotBlank())
            assertTrue("uncertainty should not be blank for ${def.term}", def.uncertainty.isNotBlank())
            assertTrue("possibleMeanings should not be empty for ${def.term}", def.possibleMeanings.isNotEmpty())
        }
    }

    @Test
    fun testScriptureEvidenceClassificationAndVerification() {
        val demo = TruthLensEngine.createFlagshipDemoInvestigation()
        assertTrue(demo.scriptureEvidence.any { it.classification == EvidenceClassification.DIRECT })
        assertTrue(demo.scriptureEvidence.any { it.classification == EvidenceClassification.CHALLENGING })
        assertTrue(demo.scriptureEvidence.any { it.classification == EvidenceClassification.SUPPORTING })

        demo.scriptureEvidence.forEach { ev ->
            assertTrue("verificationStatus should not be blank for ${ev.reference}", ev.verificationStatus.isNotBlank())
            assertTrue("supportRelationship should not be blank for ${ev.reference}", ev.supportRelationship.isNotBlank())
            assertNotNull(ev.confidence)
        }
    }

    @Test
    fun testContextHierarchyAscent() {
        val demo = TruthLensEngine.createFlagshipDemoInvestigation()
        val context = demo.contextHierarchy
        assertNotNull(context)
        context?.let {
            assertTrue(it.verse.isNotBlank())
            assertTrue(it.paragraph.isNotBlank())
            assertTrue(it.section.isNotBlank())
            assertTrue(it.chapter.isNotBlank())
            assertTrue(it.book.isNotBlank())
            assertTrue(it.canonicalConnections.isNotBlank())
            assertTrue(it.whyContextMatters.isNotBlank())
            assertTrue(it.whatChangesWithContext.isNotBlank())
        }
    }

    @Test
    fun testSteelmanAndCountercaseSections() {
        val demo = TruthLensEngine.createFlagshipDemoInvestigation()
        val steelman = demo.steelman
        assertNotNull(steelman)
        steelman?.let {
            assertTrue(it.strongestCaseSummary.isNotBlank())
            assertTrue(it.keyTexts.isNotEmpty())
            assertTrue(it.keyAssumptions.isNotEmpty())
            assertTrue(it.bestInterpretation.isNotBlank())
            assertTrue(it.supportingReasoning.isNotBlank())
            assertTrue(it.unresolvedIssues.isNotEmpty())
        }

        val countercase = demo.countercase
        assertNotNull(countercase)
        countercase?.let {
            assertTrue(it.strongestChallengeSummary.isNotBlank())
            assertTrue(it.challengingTexts.isNotEmpty())
            assertTrue(it.contraryEvidence.isNotEmpty())
            assertTrue(it.alternativeInterpretations.isNotEmpty())
            assertTrue(it.difficultPassages.isNotEmpty())
            assertTrue(it.unresolvedQuestions.isNotEmpty())
        }
    }

    @Test
    fun testAssessmentWhyAndWhatRemainsOpen() {
        val demo = TruthLensEngine.createFlagshipDemoInvestigation()
        val assessment = demo.activeAssessment
        assertNotNull(assessment)
        assessment?.let {
            assertTrue("whyExplanation must be present", it.whyExplanation.isNotBlank())
            assertTrue("confidenceExplanation must be present", it.confidenceExplanation.isNotBlank())
            assertNotNull("whatRemainsOpen must be present", it.whatRemainsOpen)
            assertTrue("unresolvedQuestions should not be empty", it.whatRemainsOpen.unresolvedQuestions.isNotEmpty())
            assertTrue("evidenceGaps should not be empty", it.whatRemainsOpen.evidenceGaps.isNotEmpty())
            assertTrue("interpretiveDisputes should not be empty", it.whatRemainsOpen.interpretiveDisputes.isNotEmpty())
            assertTrue("uncertainHistoricalClaims should not be empty", it.whatRemainsOpen.uncertainHistoricalClaims.isNotEmpty())
            assertTrue("competingExplanations should not be empty", it.whatRemainsOpen.competingExplanations.isNotEmpty())
            assertTrue("whatWouldChangeAssessment should not be empty", it.whatWouldChangeAssessment.isNotEmpty())
        }
    }

    @Test
    fun testReverseLensHypothesisChecks() {
        val demo = TruthLensEngine.createFlagshipDemoInvestigation()
        assertTrue(demo.reverseLensItems.isNotEmpty())
        demo.reverseLensItems.forEach { item ->
            assertTrue(item.assumptionTested.isNotBlank())
            assertTrue(item.expectedEvidence.isNotBlank())
            assertTrue(item.actualEvidence.isNotBlank())
            assertTrue(listOf("Match", "Mismatch", "Unknown").contains(item.matchStatus))
        }
    }

    @Test
    fun testClaimDecomposition() {
        val raw = "Jesus taught love while the Old Testament taught only harsh judgment."
        val inv = TruthLensEngine.analyzeNewClaim(raw, "User Typed")
        assertNotNull(inv.id)
        assertTrue(inv.subclaims.isNotEmpty())
        assertTrue(inv.hiddenAssumptions.isNotEmpty())
        assertTrue(inv.definitions.isNotEmpty())
        assertEquals(8, inv.worldviewAssumptions.size)
        assertNotNull(inv.activeAssessment)
        assertTrue(inv.activeAssessment?.whyExplanation?.isNotBlank() == true)
        assertTrue(inv.activeAssessment?.whatRemainsOpen?.unresolvedQuestions?.isNotEmpty() == true)
    }

    @Test
    fun testChallengeAssessmentVersionIncrement() {
        val demo = TruthLensEngine.createFlagshipDemoInvestigation()
        val initialVersion = demo.activeAssessment?.version ?: 1
        val updated = TruthLensEngine.challengeAssessment(
            demo,
            submissionType = "Passage",
            content = "Deuteronomy 20:16",
            rationale = "Questions concerning warfare instructions."
        )
        val newVersion = updated.activeAssessment?.version ?: 0
        assertEquals(initialVersion + 1, newVersion)
        assertEquals(1, updated.challenges.size)
        val challenge = updated.challenges.first()
        assertEquals(initialVersion, challenge.previousVersion)
        assertEquals(newVersion, challenge.newVersion)
        assertTrue(challenge.whatChangedSummary.isNotBlank())
    }

    @Test
    fun testUserConclusionDefaultsAndStance() {
        val demo = TruthLensEngine.createFlagshipDemoInvestigation()
        assertTrue(demo.userConclusion.isSaved)
        assertEquals(UserConfidenceStance.I_THINK, demo.userConclusion.confidenceStance)
        assertTrue(demo.userConclusion.conclusionText.isNotBlank())
        assertTrue(demo.userConclusion.reasons.isNotBlank())
    }
}
