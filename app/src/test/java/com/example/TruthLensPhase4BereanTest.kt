package com.example

import com.example.truthlens.data.model.*
import com.example.truthlens.data.repository.BereanRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class TruthLensPhase4BereanTest {

    private lateinit var bereanRepo: BereanRepository

    @Before
    fun setUp() {
        bereanRepo = BereanRepository()
    }

    @Test
    fun testAllFiveBereanLevelsPresent() {
        val challenges = bereanRepo.challenges.value
        val levelsPresent = challenges.map { it.level }.toSet()

        assertTrue(levelsPresent.contains(BereanLevel.NOTICE))
        assertTrue(levelsPresent.contains(BereanLevel.TEST))
        assertTrue(levelsPresent.contains(BereanLevel.DISCERN))
        assertTrue(levelsPresent.contains(BereanLevel.TEACH))
        assertTrue(levelsPresent.contains(BereanLevel.RESEARCH))
    }

    @Test
    fun testAllTenChallengeTypesImplemented() {
        val challenges = bereanRepo.challenges.value
        val typesPresent = challenges.map { it.challengeType }.toSet()

        assertTrue(typesPresent.contains(ChallengeType.CLAIM_IDENTIFICATION))
        assertTrue(typesPresent.contains(ChallengeType.SUBCLAIM_DETECTION))
        assertTrue(typesPresent.contains(ChallengeType.AMBIGUOUS_DEFINITIONS))
        assertTrue(typesPresent.contains(ChallengeType.SCRIPTURE_CONTEXT))
        assertTrue(typesPresent.contains(ChallengeType.HIDDEN_ASSUMPTIONS))
        assertTrue(typesPresent.contains(ChallengeType.EVIDENCE_EVALUATION))
        assertTrue(typesPresent.contains(ChallengeType.ARGUMENT_STRUCTURE))
        assertTrue(typesPresent.contains(ChallengeType.COUNTERARGUMENT))
        assertTrue(typesPresent.contains(ChallengeType.STEELMANNING))
        assertTrue(typesPresent.contains(ChallengeType.CONFIDENCE_CALIBRATION))
    }

    @Test
    fun testExampleChallengeFromSpecification() {
        // "The Bible teaches that everyone has a divine nature and salvation means awakening to it."
        // Question: "What should you test first?"
        // Learning objective: "Christian vocabulary does not automatically produce Christian theology."
        val challenges = bereanRepo.challenges.value
        val exampleChallenge = challenges.firstOrNull { it.id == "bc-1" }

        assertNotNull(exampleChallenge)
        assertTrue(exampleChallenge!!.scenario.contains("divine nature", ignoreCase = true))
        assertTrue(exampleChallenge.question.contains("What should you test first", ignoreCase = true))
        assertEquals(1, exampleChallenge.correctIndex)
        assertTrue(exampleChallenge.options[exampleChallenge.correctIndex].contains("defining", ignoreCase = true))
        assertTrue(exampleChallenge.learningObjective.contains("Christian vocabulary does not automatically produce Christian theology", ignoreCase = true))
    }

    @Test
    fun testConfidenceCalibrationDoesNotShameUncertainty() {
        val challenges = bereanRepo.challenges.value
        val challenge = challenges.first()

        // 1. User says "I DON'T KNOW YET"
        val feedbackUncertain = bereanRepo.evaluateConfidenceCalibration(
            challenge,
            UserConfidenceChoice.I_DONT_KNOW_YET,
            isCorrect = false
        )
        // Must praise/respect caution and NOT shame
        assertTrue(feedbackUncertain.contains("caution", ignoreCase = true) || feedbackUncertain.contains("humility", ignoreCase = true))
        assertFalse(feedbackUncertain.contains("shame", ignoreCase = true))
        assertFalse(feedbackUncertain.contains("ignorant", ignoreCase = true))

        // 2. User says "I KNOW" on a question where they are correct
        val feedbackKnownCorrect = bereanRepo.evaluateConfidenceCalibration(
            challenge,
            UserConfidenceChoice.I_KNOW,
            isCorrect = true
        )
        assertTrue(feedbackKnownCorrect.contains("calibrated", ignoreCase = true) || feedbackKnownCorrect.contains("justified", ignoreCase = true))

        // 3. User says "I KNOW" but answered incorrectly (warns against overconfidence)
        val feedbackKnownWrong = bereanRepo.evaluateConfidenceCalibration(
            challenge,
            UserConfidenceChoice.I_KNOW,
            isCorrect = false
        )
        assertTrue(feedbackKnownWrong.contains("overconfidence", ignoreCase = true) || feedbackKnownWrong.contains("blind", ignoreCase = true))
    }

    @Test
    fun testTeachBackEvaluatesSixDimensionsWithoutTheologicalConformity() {
        val prompt = TeachBackPrompt(
            id = "tb-test",
            topic = "Are There Two Gods in the Bible?",
            claimToExplain = "Explain how Jesus and the Old Testament reveal the same God of holy justice and patient steadfast love.",
            guidance = "Be fair, cite Scripture, context, and distinguish text from interpretation."
        )

        val explanation = """
            To understand this claim, we must distinguish between the inspired text and human interpretive assumptions. 
            The raw text of Exodus 34:6-7 and Romans 3:25 reveals God as both just and merciful. 
            In surrounding context, ancient warfare was specific redemptive judgment, not capricious anger. 
            Opponents raise fair objections regarding the moral gravity of these passages, and we must steelman their concern with charity. 
            Therefore, we have strong warrant to conclude progressive revelation reveals one unified covenant God.
        """.trimIndent()

        val feedback = bereanRepo.evaluateTeachBack(prompt, explanation)

        assertTrue(feedback.score >= 80)
        assertTrue(feedback.clarityAssessment.isNotBlank())
        assertTrue(feedback.evidenceUsage.isNotBlank())
        assertTrue(feedback.fairnessToOpposition.isNotBlank())
        assertTrue(feedback.confidenceCalibration.isNotBlank())
        assertTrue(feedback.distinctionFactVsInterpretation.isNotBlank())
        assertTrue(feedback.encouragement.contains("Acts 17:11", ignoreCase = true))
    }

    @Test
    fun testEightSkillsTrackedWithoutTheologicalCorrectnessScore() {
        val skills = bereanRepo.skills.value
        assertEquals(8, skills.size)

        val skillNames = skills.map { it.name.lowercase() }
        assertTrue(skillNames.any { it.contains("claim") })
        assertTrue(skillNames.any { it.contains("context") })
        assertTrue(skillNames.any { it.contains("definition") })
        assertTrue(skillNames.any { it.contains("assumption") })
        assertTrue(skillNames.any { it.contains("evidence") })
        assertTrue(skillNames.any { it.contains("reasoning") })
        assertTrue(skillNames.any { it.contains("counterargument") })
        assertTrue(skillNames.any { it.contains("confidence") })

        // Check that none of the skill names measure denominational conformity
        assertFalse(skillNames.any { it.contains("orthodoxy") })
        assertFalse(skillNames.any { it.contains("conformity") })
    }

    @Test
    fun testDailyBereanChallenges() {
        val dailyList = bereanRepo.dailyBereans.value
        assertTrue(dailyList.size >= 3)

        // Must include prompt specified examples
        assertTrue(dailyList.any { it.question.contains("difference between a biblical verse and a theological interpretation", ignoreCase = true) })
        assertTrue(dailyList.any { it.question.contains("hidden assumption", ignoreCase = true) })
        assertTrue(dailyList.any { it.question.contains("evidence would legitimately weaken", ignoreCase = true) })

        val initialStreak = bereanRepo.dailyStreak.value
        bereanRepo.completeDailyBerean(isCorrect = true)
        assertEquals(initialStreak + 1, bereanRepo.dailyStreak.value)
        assertTrue(bereanRepo.dailyCompletedToday.value)
    }

    @Test
    fun testMilestonesRewardLearningAndNotAttacks() {
        val milestones = bereanRepo.milestones.value
        assertTrue(milestones.isNotEmpty())

        val types = milestones.map { it.type }.toSet()
        assertTrue(types.contains(MilestoneType.COMPLETED_CHALLENGES))
        assertTrue(types.contains(MilestoneType.SKILL_MILESTONES))
        assertTrue(types.contains(MilestoneType.RESEARCH_MILESTONES))
        assertTrue(types.contains(MilestoneType.TEACH_BACK_COMPLETION))

        // Check that descriptions do not reward defeating or attacking people
        milestones.forEach { m ->
            assertFalse(m.title.contains("defeat", ignoreCase = true))
            assertFalse(m.title.contains("heretic", ignoreCase = true))
            assertFalse(m.description.contains("attack", ignoreCase = true))
        }
    }

    @Test
    fun testSelfTestSandboxWorkflow() {
        val record = SelfTestRecord(
            id = "st-user-1",
            rawClaim = "Colossians 2:8 warns Christians against all philosophy and intellectual study.",
            step1ClaimIdentified = "The speaker claims Christians should avoid academic philosophy.",
            step2EvidenceExamined = "Paul specifies 'philosophy according to human tradition and elemental spirits,' not general reasoned inquiry.",
            step3AssumptionsSpotted = "Assumes all secular inquiry is inherently demonic.",
            step4TeachBackSummary = "Paul was warning against proto-gnostic syncretism in Colossae, not logical analysis.",
            step5ResearchQuestions = "What was the Colossian heresy described by Lightfoot and Bruce?",
            confidence = UserConfidenceChoice.I_KNOW
        )

        bereanRepo.addSelfTestRecord(record)
        val records = bereanRepo.selfTestRecords.value
        assertTrue(records.any { it.id == "st-user-1" })
        assertEquals("Colossians 2:8 warns Christians against all philosophy and intellectual study.", records.first().rawClaim)
    }
}
