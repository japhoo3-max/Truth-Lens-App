package com.example.truthlens.data.repository

import com.example.truthlens.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

class BereanRepository {

    // 8 Core Discernment Skills (No theological correctness score!)
    private val _skills = MutableStateFlow<List<DiscernmentSkill>>(
        listOf(
            DiscernmentSkill("skill-claim", "Claim Identification", "Separating rhetorical packaging and emotional resonance from the actual assertions", score = 82, level = 3),
            DiscernmentSkill("skill-context", "Context Awareness", "Examining verses within their immediate paragraph, book, and canonical redemptive arc", score = 86, level = 4),
            DiscernmentSkill("skill-definitions", "Definition Analysis", "Clarifying terms in their original linguistic and theological frameworks", score = 78, level = 3),
            DiscernmentSkill("skill-assumptions", "Assumption Detection", "Uncovering underlying unstated premises about God, humanity, and reality", score = 70, level = 2),
            DiscernmentSkill("skill-evidence", "Evidence Evaluation", "Distinguishing direct canonical evidence, secondary support, and non-germane claims", score = 80, level = 3),
            DiscernmentSkill("skill-reasoning", "Reasoning & Logic", "Checking validity between premises and conclusions without non-sequiturs", score = 74, level = 3),
            DiscernmentSkill("skill-counterarg", "Counterargument & Steelmanning", "Fairly formulating the strongest reasonable representation of an opposing view", score = 84, level = 4),
            DiscernmentSkill("skill-confidence", "Confidence Calibration", "Aligning personal certainty to the actual evidentiary weight without dogmatism", score = 88, level = 4)
        )
    )
    val skills: StateFlow<List<DiscernmentSkill>> = _skills.asStateFlow()

    // Challenges across all 5 Levels and 10 Challenge Types
    private val _challenges = MutableStateFlow<List<BereanChallenge>>(
        listOf(
            // 1. LEVEL 1: NOTICE — Challenge Type: AMBIGUOUS_DEFINITIONS / CLAIM_IDENTIFICATION (Example required by prompt)
            BereanChallenge(
                id = "bc-1",
                level = BereanLevel.NOTICE,
                challengeType = ChallengeType.AMBIGUOUS_DEFINITIONS,
                title = "Christian Vocabulary vs. Christian Theology",
                scenario = "A popular podcast asserts: 'The Bible teaches that everyone has a divine nature and salvation means awakening to it.'",
                question = "What should you test first as a discerning Berean?",
                options = listOf(
                    "Whether the speaker cited verses mentioning the words 'divine' or 'Christ'",
                    "How the speaker is defining 'divine nature' and 'salvation' compared to apostolic biblical usage",
                    "How many people agree with the speaker or how inspiring the message sounds",
                    "Whether to immediately denounce the speaker on social media"
                ),
                correctIndex = 1,
                explanation = "Christian vocabulary does not automatically produce Christian theology. Words like 'divine nature' (2 Peter 1:4) mean participating in moral communion with God through regeneration, NOT that humans are ontologically divine deities. Definitions must be established before arguments can be evaluated.",
                corePrinciple = "Words matter. Christian vocabulary does not automatically produce Christian theology.",
                learningObjective = "Christian vocabulary does not automatically produce Christian theology.",
                idealConfidence = UserConfidenceChoice.I_KNOW,
                confidenceCalibrationAdvice = "High confidence is justified here: examining definitions is the universally required first step in evaluating doctrinal claims."
            ),

            // 2. LEVEL 1: NOTICE — Challenge Type: SUBCLAIM_DETECTION
            BereanChallenge(
                id = "bc-2",
                level = BereanLevel.NOTICE,
                challengeType = ChallengeType.SUBCLAIM_DETECTION,
                title = "Compound Claims & Hidden Inferences",
                scenario = "A viral video asserts: 'God is love (1 John 4:8); therefore, all sincere religious paths lead to eternal life, and any doctrine of final judgment is immoral.'",
                question = "How many distinct subclaims make up this compound assertion?",
                options = listOf(
                    "1 single assertion that cannot be broken down",
                    "3 distinct subclaims: (a) God is love, (b) all sincere paths save, (c) final judgment is immoral",
                    "Only the claim that 1 John was forged",
                    "None, because it is an emotion rather than a claim"
                ),
                correctIndex = 1,
                explanation = "A foundational premise ('God is love') is bundled with two independent theological conclusions (universalism and moral critique of judgment). Discerning readers must unpack each subclaim independently rather than accepting the whole package wholesale.",
                corePrinciple = "Peel compound claims into individual assertions before testing each with Scripture.",
                learningObjective = "Compound arguments often slip invalid conclusions behind uncontroversial premises.",
                idealConfidence = UserConfidenceChoice.I_KNOW,
                confidenceCalibrationAdvice = "High confidence is appropriate: grammatical and logical decomposition clearly reveals three separate propositions."
            ),

            // 3. LEVEL 2: TEST — Challenge Type: SCRIPTURE_CONTEXT
            BereanChallenge(
                id = "bc-3",
                level = BereanLevel.TEST,
                challengeType = ChallengeType.SCRIPTURE_CONTEXT,
                title = "The Power of Surrounding Context",
                scenario = "A business mentor quotes Philippians 4:13: 'I can do all things through him who strengthens me' to promise guaranteed commercial wealth and professional promotion.",
                question = "What does the immediate surrounding paragraph (Philippians 4:11-12) reveal about 'all things'?",
                options = listOf(
                    "It promises earthly victory and material prosperity for faithful Christians",
                    "It specifically refers to Paul's ability to endure severe hardship, poverty, hunger, and prison with Christ-given contentment",
                    "It is an open-ended formula for any personal goal",
                    "It applies only to Jewish Christians living under Roman taxation"
                ),
                correctIndex = 1,
                explanation = "In verses 11-12, Paul explicitly defines his context: 'I have learned in whatever situation I am to be content. I know how to be brought low, and I know how to abound... in facing plenty and hunger.' 'All things' refers to enduring all afflictions, not guaranteeing worldly triumph.",
                corePrinciple = "Context determines meaning. A text taken out of context becomes a pretext.",
                learningObjective = "Surrounding verses constrain the author's intended scope.",
                idealConfidence = UserConfidenceChoice.I_KNOW,
                confidenceCalibrationAdvice = "Textual evidence is directly in the text of Philippians 4:11-12; certain knowledge is fully warranted."
            ),

            // 4. LEVEL 2: TEST — Challenge Type: EVIDENCE_EVALUATION
            BereanChallenge(
                id = "bc-4",
                level = BereanLevel.TEST,
                challengeType = ChallengeType.EVIDENCE_EVALUATION,
                title = "Distinguishing Direct Evidence from Analogy",
                scenario = "In a sermon, a teacher states: 'The solar system has one sun with planets orbiting it, just as God is one with humans orbiting His will. Therefore, the solar system is direct proof of monotheism.'",
                question = "How should a discerning listener classify this solar system example?",
                options = listOf(
                    "Direct biblical and scientific proof of Yahweh's existence",
                    "A pedagogical analogy or illustration, NOT direct evidential proof",
                    "Heretical astronomy that must be forbidden",
                    "Proof that polytheism is true"
                ),
                correctIndex = 1,
                explanation = "Analogies may be illustrative, but illustrations are not evidence. Conflating poetic analogies with evidential proof produces fragile faith when an analogy breaks down.",
                corePrinciple = "Distinguish illustrations from evidence. An analogy explains; evidence verifies.",
                learningObjective = "Never mistake an illustration for proof.",
                idealConfidence = UserConfidenceChoice.I_KNOW,
                confidenceCalibrationAdvice = "Clear category distinction between metaphor and evidentiary warrant."
            ),

            // 5. LEVEL 3: DISCERN — Challenge Type: HIDDEN_ASSUMPTIONS
            BereanChallenge(
                id = "bc-5",
                level = BereanLevel.DISCERN,
                challengeType = ChallengeType.HIDDEN_ASSUMPTIONS,
                title = "Exposing Hidden Presuppositions",
                scenario = "A speaker argues: 'Modern science has shown that dead men do not rise naturally; therefore, the resurrection of Jesus must be a myth created by grieving disciples.'",
                question = "What unstated philosophical assumption drives this conclusion?",
                options = listOf(
                    "The assumption that ancient people did not know dead bodies usually stay dead",
                    "Naturalism: The presupposition that the natural order is a closed system with no transcendent Creator who can act within history",
                    "The assumption that Paul wrote in Hebrew",
                    "The assumption that the disciples were trained scientists"
                ),
                correctIndex = 1,
                explanation = "Ancient people also knew that dead people stay dead—that is why the resurrection astonished them! The speaker's argument does not rely on science, but on the unproven philosophical assumption of philosophical naturalism (that God cannot or does not intervene in history).",
                corePrinciple = "Look beneath the rhetoric. Philosophical assumptions often drive theological skepticism.",
                learningObjective = "Distinguish scientific descriptions from philosophical naturalism.",
                idealConfidence = UserConfidenceChoice.I_KNOW,
                confidenceCalibrationAdvice = "The philosophical presupposition is transparent upon analyzing the premise."
            ),

            // 6. LEVEL 3: DISCERN — Challenge Type: ARGUMENT_STRUCTURE
            BereanChallenge(
                id = "bc-6",
                level = BereanLevel.DISCERN,
                challengeType = ChallengeType.ARGUMENT_STRUCTURE,
                title = "Proximity and Resemblance vs Causal Derivation",
                scenario = "An article claims: 'Ancient mystery cults in 200 BC had rituals involving washing with water and communal meals. Therefore, Christian baptism and communion were plagiarized from pagan cults.'",
                question = "What logical error is present in this historical inference?",
                options = listOf(
                    "Pagan religions never existed in the Greco-Roman world",
                    "Similarity in human religious motifs (washing, meals) does not prove causal dependency or historical derivation",
                    "Christianity only began in the 4th century",
                    "No Christians were ever baptized in water"
                ),
                correctIndex = 1,
                explanation = "Resemblance does not equal causation. Christian baptism grew out of Jewish mikveh purification rites and John's prophetic baptism, and communion derived directly from the Jewish Passover meal. Superficial similarity is not proof of copying.",
                corePrinciple = "Proximity is not proof. Conceptual similarity is distinct from documented historical derivation.",
                learningObjective = "Check historical pedigree rather than assuming similarity equals plagiarism.",
                idealConfidence = UserConfidenceChoice.I_THINK,
                confidenceCalibrationAdvice = "Reasonable confidence is warranted: historical scholarship demonstrates Jewish liturgical roots."
            ),

            // 7. LEVEL 4: TEACH — Challenge Type: STEELMANNING
            BereanChallenge(
                id = "bc-7",
                level = BereanLevel.TEACH,
                challengeType = ChallengeType.STEELMANNING,
                title = "Steelmanning the Moral Objection",
                scenario = "A skeptic asks: 'How can you read Deuteronomy 7 and 1 Samuel 15 with their accounts of ancient warfare and still claim that God is good and loving?'",
                question = "How does a Berean practicing steelmanning first respond to this questioner?",
                options = listOf(
                    "Dismiss the questioner as an enemy of God with evil motives",
                    "Acknowledge the genuine moral gravity and emotional difficulty of ancient warfare texts, demonstrating respect for the questioner's moral seriousness",
                    "Claim that the Old Testament was secretly replaced and no longer matters",
                    "Pretend that warfare narratives do not exist in Scripture"
                ),
                correctIndex = 1,
                explanation = "Steelmanning means taking the questioner's objection in its most serious, thoughtful form. Acknowledging the real difficulty shows love for the inquirer and opens the door for patient theological reflection on divine justice, human depravity, and redemptive history.",
                corePrinciple = "Be fair. Strong arguments deserve strong, compassionate responses.",
                learningObjective = "Steelmanning builds credibility and honors truth over rhetorical triumph.",
                idealConfidence = UserConfidenceChoice.I_KNOW,
                confidenceCalibrationAdvice = "Apostolic instruction (1 Peter 3:15: 'with gentleness and respect') warrants firm commitment to steelmanning."
            ),

            // 8. LEVEL 4: TEACH — Challenge Type: COUNTERARGUMENT
            BereanChallenge(
                id = "bc-8",
                level = BereanLevel.TEACH,
                challengeType = ChallengeType.COUNTERARGUMENT,
                title = "Testing Your Own Position Against Objections",
                scenario = "You hold the view that God's sovereignty determines every human decision. A fellow Christian asks: 'If so, how does Scripture hold humans genuinely blameworthy when they sin (e.g. Genesis 50:20, Acts 2:23)?'",
                question = "What is the most intellectually honest Berean response?",
                options = listOf(
                    "Refuse to answer and accuse them of lack of faith",
                    "Acknowledge the biblical tension between divine sovereignty and creaturely moral accountability, exploring how Scripture affirms both without simplistic denial",
                    "Claim that humans have zero responsibility for any evil they commit",
                    "Deny that God has any knowledge of future events"
                ),
                correctIndex = 1,
                explanation = "Mature discernment embraces biblical mysteries where Scripture affirms both realities (God's providence and human moral responsibility). Honest counterargument recognition preserves humility and prevents sectarian caricature.",
                corePrinciple = "Face the strongest objection to your own position with intellectual honesty.",
                learningObjective = "Counterarguments refine truth and guard against oversimplification.",
                idealConfidence = UserConfidenceChoice.I_THINK,
                confidenceCalibrationAdvice = "Humility ('I THINK' or acknowledging tension) is more calibrated than dogmatic overreach on complex antinomies."
            ),

            // 9. LEVEL 5: RESEARCH — Challenge Type: CONFIDENCE_CALIBRATION (Non-shaming uncertainty)
            BereanChallenge(
                id = "bc-9",
                level = BereanLevel.RESEARCH,
                challengeType = ChallengeType.CONFIDENCE_CALIBRATION,
                title = "Calibrating Confidence on Disputed Interpretations",
                scenario = "A commentator insists: 'The Millennium in Revelation 20 can only be understood as a literal, future 1,000-year earthly reign, and anyone who disagrees is denying the authority of Scripture.'",
                question = "How should an informed Berean calibrate confidence regarding eschatological millennial views (Premillennialism, Amillennialism, Postmillennialism)?",
                options = listOf(
                    "Agree that anyone with a different view must be an apostate",
                    "Recognize that faithful, bible-believing scholars across church history hold differing views on apocalyptic genre, and calibrate dogmatism accordingly",
                    "Throw out the book of Revelation entirely",
                    "Assume whatever view your favorite preacher holds must be infallible"
                ),
                correctIndex = 1,
                explanation = "Genre matters. Apocalyptic literature uses symbolic numbers (e.g. Revelation 7:4, 21:16). Historical orthodox Christianity includes premillennial, amillennial, and postmillennial convictions. Calibrating confidence means distinguishing cardinal doctrines from secondary interpretations.",
                corePrinciple = "Calibrate confidence to evidentiary clarity. In essentials unity; in non-essentials liberty.",
                learningObjective = "Calibrate dogmatism to textual clarity and interpretive consensus.",
                idealConfidence = UserConfidenceChoice.I_DONT_KNOW_YET,
                confidenceCalibrationAdvice = "Expressing cautious inference ('I SUSPECT') or humility ('I DON'T KNOW YET') reflects wisdom on apocalyptic symbolism."
            ),

            // 10. LEVEL 5: RESEARCH — Challenge Type: CLAIM_IDENTIFICATION & RESEARCH
            BereanChallenge(
                id = "bc-10",
                level = BereanLevel.RESEARCH,
                challengeType = ChallengeType.CLAIM_IDENTIFICATION,
                title = "Manuscript Evidence & Textual Criticism",
                scenario = "A critic posts: 'The Bible was altered thousands of times by medieval monks, so we have no way of knowing what the original apostles wrote.'",
                question = "What primary historical research data corrects this overstatement?",
                options = listOf(
                    "All original autographs written by the apostles' own hands are preserved in the Vatican",
                    "Over 5,800 Greek New Testament manuscripts survive, and the vast majority of variations are spelling and word order with no core doctrine affected",
                    "No ancient manuscripts have ever been discovered",
                    "The Bible was first written in Latin in 1611"
                ),
                correctIndex = 1,
                explanation = "Textual criticism demonstrates remarkable preservation. With nearly 6,000 Greek manuscripts, 10,000 Latin manuscripts, and early patristic citations, scholars can reconstruct the original text with over 99% agreement on all substantive theological passages.",
                corePrinciple = "Check primary sources. Sweeping historical claims collapse under manuscript data.",
                learningObjective = "Investigate historical provenance with primary source evidence.",
                idealConfidence = UserConfidenceChoice.I_KNOW,
                confidenceCalibrationAdvice = "Textual manuscript data is an established historical fact with thousands of physical artifacts."
            )
        )
    )
    val challenges: StateFlow<List<BereanChallenge>> = _challenges.asStateFlow()

    // Daily Berean Challenges (Concise, daily discernment prompts)
    private val _dailyBereans = MutableStateFlow<List<DailyBerean>>(
        listOf(
            DailyBerean(
                id = "db-1",
                dateString = "Today's Berean Question",
                question = "What is the primary difference between a biblical verse and a theological interpretation?",
                contextSnippet = "Romans 8:28 is often quoted: 'All things work together for good.'",
                options = listOf(
                    "A verse is the inspired raw text; an interpretation is the human explanation of what the text means and how it applies",
                    "There is no difference; every reader's first impression is infallible",
                    "Interpretations are always evil",
                    "Verses only apply to their original century"
                ),
                correctIndex = 0,
                discernmentInsight = "A verse is the objective data; your explanation is an inference. Conflating your interpretation with the verse itself creates dogmatism where questioning the interpretation feels like questioning God.",
                coreRule = "Distinguish the inspired text from human interpretive frameworks."
            ),
            DailyBerean(
                id = "db-2",
                dateString = "Assumption Scanner",
                question = "What hidden assumption is embedded inside: 'If God were good, He would never allow innocent suffering'?",
                contextSnippet = "Examining the problem of evil with philosophical discernment.",
                options = listOf(
                    "That suffering is always pleasant",
                    "That humans possess comprehensive knowledge to know God has no morally sufficient reason for permitting suffering",
                    "That God does not exist",
                    "That the world was created yesterday"
                ),
                correctIndex = 1,
                discernmentInsight = "The argument assumes that if a finite human cannot see a reason for suffering, an infinite Creator cannot have one. Unpacking this assumption restores epistemic humility.",
                coreRule = "Unpack hidden premises before evaluating moral conclusions."
            ),
            DailyBerean(
                id = "db-3",
                dateString = "Falsification Test",
                question = "What kind of evidence would legitimately weaken your theological conclusion?",
                contextSnippet = "The Berean mindset welcomes rigorous testing.",
                options = listOf(
                    "No evidence could ever weaken my conclusions under any circumstance",
                    "Clear contradictory textual evidence in the original Greek or Hebrew and unified canonical context",
                    "Someone who is unkind disagreeing with me",
                    "A viral post on social media"
                ),
                correctIndex = 1,
                discernmentInsight = "If a belief cannot state what evidence would count against it, it is a dogma insulated from truth. Bereans test against the Scriptures daily (Acts 17:11).",
                coreRule = "True beliefs are strengthened by being open to contrary evidence."
            )
        )
    )
    val dailyBereans: StateFlow<List<DailyBerean>> = _dailyBereans.asStateFlow()

    private val _dailyStreak = MutableStateFlow(3)
    val dailyStreak: StateFlow<Int> = _dailyStreak.asStateFlow()

    private val _dailyCompletedToday = MutableStateFlow(false)
    val dailyCompletedToday: StateFlow<Boolean> = _dailyCompletedToday.asStateFlow()

    // Gamification Milestones (Rewarding learning and discernment, NOT sectarianism or attacks)
    private val _milestones = MutableStateFlow<List<BereanMilestone>>(
        listOf(
            BereanMilestone("m-chal-1", MilestoneType.COMPLETED_CHALLENGES, "Apprentice Inquirer", "Complete your first Berean discernment challenge", progress = 1, target = 1, isUnlocked = true, badgeIcon = "lens"),
            BereanMilestone("m-chal-5", MilestoneType.COMPLETED_CHALLENGES, "Textual Watchman", "Complete 5 distinct discernment challenges", progress = 3, target = 5, isUnlocked = false, badgeIcon = "book"),
            BereanMilestone("m-skill-context", MilestoneType.SKILL_MILESTONES, "Context Guardian", "Reach 85+ score in Context Awareness", progress = 86, target = 85, isUnlocked = true, badgeIcon = "layers"),
            BereanMilestone("m-skill-confidence", MilestoneType.SKILL_MILESTONES, "Calibrated Thinker", "Demonstrate high confidence calibration without dogmatism", progress = 88, target = 85, isUnlocked = true, badgeIcon = "balance"),
            BereanMilestone("m-research-manuscript", MilestoneType.RESEARCH_MILESTONES, "Source Verifier", "Examine manuscript provenance in Level 5 Research", progress = 1, target = 2, isUnlocked = false, badgeIcon = "search"),
            BereanMilestone("m-teach-fair", MilestoneType.TEACH_BACK_COMPLETION, "Bridge Builder", "Complete a Teach-Back scoring 85+ on fairness and distinction of fact", progress = 1, target = 1, isUnlocked = true, badgeIcon = "speech")
        )
    )
    val milestones: StateFlow<List<BereanMilestone>> = _milestones.asStateFlow()

    // Teach-Back Prompts
    private val _teachBackPrompts = MutableStateFlow<List<TeachBackPrompt>>(
        listOf(
            TeachBackPrompt(
                id = "tb-1",
                topic = "Are There Two Gods in the Bible?",
                claimToExplain = "Explain how Jesus and the Old Testament reveal the same God of holy justice and patient steadfast love.",
                guidance = "Be fair to the genuine moral difficulty of ancient warfare texts, quote Scripture in context, and explain progressive revelation."
            ),
            TeachBackPrompt(
                id = "tb-2",
                topic = "Philippians 4:13 in Context",
                claimToExplain = "Explain to someone what Paul means by 'I can do all things through him who strengthens me' without prooftexting.",
                guidance = "Cite verses 11-12, explain contentment in suffering and hunger, and contrast worldly ambition with Christian endurance."
            ),
            TeachBackPrompt(
                id = "tb-3",
                topic = "Christian Vocabulary vs Christian Theology",
                claimToExplain = "Explain why someone using words like 'Christ' and 'salvation' might actually be teaching New Age pantheism.",
                guidance = "Clarify definition vs vocabulary, reference 2 Peter 1:4 and Colossians 2:8, and explain why definitions matter."
            )
        )
    )
    val teachBackPrompts: StateFlow<List<TeachBackPrompt>> = _teachBackPrompts.asStateFlow()

    // Self-Test Records ("I Can Test This Myself")
    private val _selfTestRecords = MutableStateFlow<List<SelfTestRecord>>(
        listOf(
            SelfTestRecord(
                id = "st-1",
                rawClaim = "Jeremiah 29:11 guarantees that I will have a prosperous career and never experience financial lack.",
                step1ClaimIdentified = "Claim: God promises individual earthly prosperity to modern believers.",
                step2EvidenceExamined = "Jeremiah 29 is addressed to Jewish exiles in Babylon facing 70 years of captivity, not 21st-century personal wealth.",
                step3AssumptionsSpotted = "Assumes national covenant promises directly apply unconditionally to modern personal finances.",
                step4TeachBackSummary = "God's plans for Judah were redemptive hope after discipline, not a prosperity blank check.",
                step5ResearchQuestions = "How did the Babylonian exile end under Cyrus? How does Christ fulfill the new covenant in Jeremiah 31?",
                confidence = UserConfidenceChoice.I_KNOW
            )
        )
    )
    val selfTestRecords: StateFlow<List<SelfTestRecord>> = _selfTestRecords.asStateFlow()

    /**
     * Confidence Calibration Logic:
     * Evaluates user certainty choice against the question nature.
     * CRITICAL RULE: NEVER shame uncertainty! Commend intellectual humility.
     */
    fun evaluateConfidenceCalibration(
        challenge: BereanChallenge,
        userConfidence: UserConfidenceChoice,
        isCorrect: Boolean
    ): String {
        return when {
            // User chose uncertainty on a complex or nuanced question
            userConfidence == UserConfidenceChoice.I_DONT_KNOW_YET || userConfidence == UserConfidenceChoice.I_SUSPECT -> {
                if (isCorrect) {
                    "Commendable intellectual humility! Even though you answered correctly, acknowledging that this requires careful study ('${userConfidence.label}') protects you from overconfident dogmatism. Great discerners hold provisional conclusions with grace."
                } else {
                    "Wise caution! Pausing to say '${userConfidence.label}' when encountering unfamiliar or nuanced claims is a sign of mature discernment. Recognizing what you don't know yet is the essential first step to accurate research."
                }
            }
            // User expressed high certainty
            userConfidence == UserConfidenceChoice.I_KNOW -> {
                if (isCorrect) {
                    if (challenge.idealConfidence == UserConfidenceChoice.I_KNOW) {
                        "Well calibrated! High certainty ('I KNOW') was justified because the textual evidence directly answers this question without ambiguity."
                    } else {
                        "Good answer, but notice: You selected 'I KNOW' on an issue with significant interpretive nuance. In historical and apocalyptic studies, calibrating to 'I THINK' or 'I SUSPECT' guards against dogmatic overreach."
                    }
                } else {
                    "Calibrate carefully: You felt completely certain ('I KNOW'), but missed the key distinction. Overconfidence often blinds us to subtle shifts in vocabulary or surrounding context. Cultivating gentle skepticism of initial impressions prevents deception."
                }
            }
            // User chose I THINK
            else -> {
                if (isCorrect) {
                    "Balanced calibration! 'I THINK' represents a healthy, reasoned stance supported by strong contextual evidence while leaving room for respectful dialogue."
                } else {
                    "A thoughtful attempt. Reviewing the core principle will help strengthen your evidentiary foundation."
                }
            }
        }
    }

    /**
     * Teach It Back Evaluation across all 6 Dimensions:
     * 1. Clarity
     * 2. Evidence
     * 3. Context
     * 4. Fairness & Steelmanning
     * 5. Distinction between Fact and Interpretation
     * 6. Confidence Calibration
     *
     * DOES NOT grade theological conformity; grades discernment rigor and charity.
     */
    fun evaluateTeachBack(prompt: TeachBackPrompt, userText: String): TeachBackFeedback {
        val wordCount = userText.trim().split(Regex("\\s+")).filter { it.isNotBlank() }.size
        val hasScripture = userText.contains(Regex("(Matthew|Exodus|John|Romans|Corinthians|Acts|Peter|Timothy|Psalm|verse|scripture|chapter|passage)", RegexOption.IGNORE_CASE))
        val hasContext = userText.contains(Regex("(context|surrounding|author|original|audience|history|covenant|progressive)", RegexOption.IGNORE_CASE))
        val hasFairness = userText.contains(Regex("(understand|fair|perspective|objection|steelman|tension|respect|charity|questioner)", RegexOption.IGNORE_CASE))
        val hasFactVsInterp = userText.contains(Regex("(text|fact|interpret|meaning|assume|deduce|distinguish|difference)", RegexOption.IGNORE_CASE))
        val hasConfidence = userText.contains(Regex("(certain|probable|likely|suggest|indicate|humility|evidence|warrant)", RegexOption.IGNORE_CASE))

        var calculatedScore = 50
        if (wordCount >= 25) calculatedScore += 10
        if (wordCount >= 50) calculatedScore += 10
        if (hasScripture) calculatedScore += 8
        if (hasContext) calculatedScore += 8
        if (hasFairness) calculatedScore += 8
        if (hasFactVsInterp) calculatedScore += 8

        val finalScore = calculatedScore.coerceIn(40, 98)

        // Update teach-back milestone
        _milestones.update { list ->
            list.map { m ->
                if (m.type == MilestoneType.TEACH_BACK_COMPLETION && finalScore >= 80) {
                    m.copy(progress = m.target, isUnlocked = true)
                } else m
            }
        }

        // Boost counterargument and reasoning skills
        _skills.update { list ->
            list.map { s ->
                when (s.id) {
                    "skill-counterarg" -> s.copy(score = (s.score + 3).coerceAtMost(100))
                    "skill-reasoning" -> s.copy(score = (s.score + 2).coerceAtMost(100))
                    "skill-confidence" -> s.copy(score = (s.score + 2).coerceAtMost(100))
                    else -> s
                }
            }
        }

        return TeachBackFeedback(
            score = finalScore,
            clarityAssessment = if (wordCount >= 30) {
                "Clear and logically structured explanation. Ideas flow smoothly with coherent pedagogical transitions."
            } else {
                "Concise overview. Expanding on your logical transitions will provide greater clarity for a searching reader."
            },
            evidenceUsage = if (hasScripture) {
                "Commendable grounding in biblical text references and historical milestones."
            } else {
                "Consider integrating specific chapter and verse citations to ground your explanation in primary source evidence."
            },
            fairnessToOpposition = if (hasFairness) {
                "Exceptional intellectual charity! You steelmanned the opposing dilemma without caricaturing their motives or resorting to ad hominem."
            } else {
                "Make sure to articulate why someone might find the opposing viewpoint appealing or emotionally resonant before offering your analysis."
            },
            distinctionFactVsInterpretation = if (hasFactVsInterp) {
                "Exemplary demarcation between raw textual facts and theological inferences. You did not confuse your interpretation with the inspired text itself."
            } else {
                "Helpful: Clearly designate what the verse explicitly states versus what human theology infers from it."
            },
            confidenceCalibration = if (hasConfidence) {
                "Well calibrated. Your tone reflects firm conviction on cardinal points accompanied by intellectual modesty on secondary inferences."
            } else {
                "Appropriate tone. Continue balancing steadfast truth with gentleness and respect."
            },
            encouragement = "Acts 17:11 commendation: Explaining truth with charity, precision, and contextual depth makes you an equipping teacher in the body of Christ."
        )
    }

    fun completeDailyBerean(isCorrect: Boolean) {
        _dailyCompletedToday.value = true
        if (isCorrect) {
            _dailyStreak.update { it + 1 }
            _skills.update { list ->
                list.map { it.copy(score = (it.score + 1).coerceAtMost(100)) }
            }
        }
    }

    fun recordChallengeCompleted(challengeId: String, isCorrect: Boolean, challengeType: ChallengeType) {
        if (isCorrect) {
            // Update challenge progress milestones
            _milestones.update { list ->
                list.map { m ->
                    if (m.type == MilestoneType.COMPLETED_CHALLENGES) {
                        val newProg = (m.progress + 1).coerceAtMost(m.target)
                        m.copy(progress = newProg, isUnlocked = newProg >= m.target)
                    } else m
                }
            }

            // Update matching skill
            val skillTargetId = when (challengeType) {
                ChallengeType.CLAIM_IDENTIFICATION -> "skill-claim"
                ChallengeType.SUBCLAIM_DETECTION -> "skill-claim"
                ChallengeType.AMBIGUOUS_DEFINITIONS -> "skill-definitions"
                ChallengeType.SCRIPTURE_CONTEXT -> "skill-context"
                ChallengeType.HIDDEN_ASSUMPTIONS -> "skill-assumptions"
                ChallengeType.EVIDENCE_EVALUATION -> "skill-evidence"
                ChallengeType.ARGUMENT_STRUCTURE -> "skill-reasoning"
                ChallengeType.COUNTERARGUMENT -> "skill-counterarg"
                ChallengeType.STEELMANNING -> "skill-counterarg"
                ChallengeType.CONFIDENCE_CALIBRATION -> "skill-confidence"
            }

            _skills.update { list ->
                list.map { s ->
                    if (s.id == skillTargetId) {
                        s.copy(score = (s.score + 4).coerceAtMost(100))
                    } else {
                        s.copy(score = (s.score + 1).coerceAtMost(100))
                    }
                }
            }
        }
    }

    fun addSelfTestRecord(record: SelfTestRecord) {
        _selfTestRecords.update { listOf(record) + it }
        // Update research milestone
        _milestones.update { list ->
            list.map { m ->
                if (m.type == MilestoneType.RESEARCH_MILESTONES) {
                    val newP = (m.progress + 1).coerceAtMost(m.target)
                    m.copy(progress = newP, isUnlocked = newP >= m.target)
                } else m
            }
        }
    }
}
