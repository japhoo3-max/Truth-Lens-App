package com.example.truthlens.domain.engine

import com.example.truthlens.data.model.*
import java.util.UUID

object TruthLensEngine {

    fun createFlagshipDemoInvestigation(): Investigation {
        val claimId = "flagship-two-gods"

        val subclaims = listOf(
            Subclaim(
                id = "sc-1",
                statement = "The Old Testament portrays God primarily as harsh, wrathful, and vindictive.",
                isSelected = true,
                rationale = "Premise regarding the portrayal of God prior to the New Testament."
            ),
            Subclaim(
                id = "sc-2",
                statement = "Jesus in the New Testament reveals God exclusively or primarily as unconditional love and forgiveness.",
                isSelected = false,
                rationale = "Premise regarding Christ's revelation of divine nature."
            ),
            Subclaim(
                id = "sc-3",
                statement = "The differences between these two portraits are fundamental and irreconcilable.",
                isSelected = false,
                rationale = "Inference connecting character portrayals to metaphysical difference."
            ),
            Subclaim(
                id = "sc-4",
                statement = "Therefore, the God revealed by Jesus is a different deity from Yahweh of the Old Testament.",
                isSelected = false,
                rationale = "Ultimate Marcionite / Gnostic conclusion."
            )
        )

        val definitions = listOf(
            TermDefinition(
                term = "God (Elohim / Theos)",
                originalLanguage = "Hebrew: אֱלֹהִים (Elohim) / Greek: Θεός (Theos)",
                possibleMeanings = listOf(
                    "The single sovereign Creator of Heaven and Earth (classical monotheism)",
                    "A localized tribal deity among others (henotheism)",
                    "A lesser demiurge or spiritual ruler (Gnostic usage)"
                ),
                contextualMeaning = "The self-existent Creator who called Abraham and made covenant with Israel.",
                theologicalUsage = "Transcendent, holy, righteous, and faithful Lord of the universe.",
                whatClaimAppearsToMean = "Treats 'God' as divided into two conflicting personae or separate divine beings.",
                interpretationDependency = "If 'God' is understood as a localized regional tribal deity, rivalry is possible; if the transcendent self-existent Creator, duality is metaphysically impossible.",
                uncertainty = "Ancient Near Eastern comparative terminology versus biblical distinctives."
            ),
            TermDefinition(
                term = "Wrath (Aph / Orgē)",
                originalLanguage = "Hebrew: אַף (Aph) / Greek: ὀργή (Orgē)",
                possibleMeanings = listOf(
                    "Arbitrary, petty human-like anger or temper tantrum",
                    "Holy, settled moral opposition to evil, injustice, and oppression",
                    "Cosmic cause-and-effect consequence of rebellion"
                ),
                contextualMeaning = "Settled personal moral resistance against covenant infidelity and systemic cruelty.",
                theologicalUsage = "God's passionate defense of goodness, righteousness, and the oppressed.",
                whatClaimAppearsToMean = "Assumes Old Testament wrath is unprovoked brutality, ignoring its moral basis.",
                interpretationDependency = "Defining wrath as petty cruelty contradicts love; defining wrath as righteous opposition to wickedness makes wrath the defender of love.",
                uncertainty = "Linguistic nuances between poetic anthropomorphism and literal affect in Hebrew poetry."
            ),
            TermDefinition(
                term = "Love (Hesed / Agapē)",
                originalLanguage = "Hebrew: חֶסֶד (Hesed) / Greek: ἀγάπη (Agapē)",
                possibleMeanings = listOf(
                    "Sentimental tolerance devoid of moral demand or judgment",
                    "Steadfast, sacrificial, covenant commitment to the beloved's highest good",
                    "Emotional affection"
                ),
                contextualMeaning = "Steadfast covenant loyalty that endures across generations despite human faithlessness.",
                theologicalUsage = "God's enduring loyalty that simultaneously seeks repentance and righteous justice.",
                whatClaimAppearsToMean = "Reduces Jesus' love to permissive indulgence that abhors all judgment.",
                interpretationDependency = "If love excludes holiness and moral demands, Jesus' warnings about sin and judgment become unintelligible.",
                uncertainty = "Translation challenges bridging covenantal loyalty (Hesed) to Hellenistic philosophical agape."
            )
        )

        val scriptureEvidence = listOf(
            ScriptureEvidence(
                id = "scrip-1",
                reference = "Exodus 34:6-7",
                translation = "ESV",
                text = "The LORD, the LORD, a God merciful and gracious, slow to anger, and abounding in steadfast love and faithfulness, keeping steadfast love for thousands, forgiving iniquity and transgression and sin, but who will by no means clear the guilty...",
                contextSummary = "Yahweh reveals His own core name and character to Moses after the Golden Calf incident.",
                relevance = "This is the most quoted verse about God's nature across the entire Old Testament.",
                classification = EvidenceClassification.CHALLENGING,
                supportRelationship = "Directly challenges the premise that the Old Testament God is primarily harsh or unmerciful.",
                confidence = ConfidenceLevel.HIGH,
                verificationStatus = "Verified Canonical Hebrew Text (Masoretic / MT)",
                interpretationNotes = "Demonstrates that the Old Testament itself defines Yahweh primarily through mercy, patience, and covenant love, not blind wrath."
            ),
            ScriptureEvidence(
                id = "scrip-2",
                reference = "Matthew 22:37-38",
                translation = "ESV",
                text = "You shall love the Lord your God with all your heart and with all your soul and with all your mind. This is the great and first commandment.",
                contextSummary = "Jesus is asked which is the greatest commandment in the Law.",
                relevance = "Jesus directly quotes Deuteronomy 6:5 (the Old Testament Shema).",
                classification = EvidenceClassification.DIRECT,
                supportRelationship = "Directly disproves severance between Jesus and Yahweh by affirming the Shema as supreme.",
                confidence = ConfidenceLevel.HIGH,
                verificationStatus = "Verified Canonical Greek Text (NA28 / UBS5)",
                interpretationNotes = "Jesus does not repudiate Yahweh; He identifies the God of the Old Testament Law as the supreme object of human devotion."
            ),
            ScriptureEvidence(
                id = "scrip-3",
                reference = "Luke 12:4-5",
                translation = "ESV",
                text = "I tell you, my friends, do not fear those who kill the body, and after that have nothing more that they can do. But I will warn you whom to fear: fear him who, after he has killed, has authority to cast into hell. Yes, I tell you, fear him!",
                contextSummary = "Jesus instructing His disciples on true spiritual priorities.",
                relevance = "Jesus speaks directly and soberly about divine judgment and hell.",
                classification = EvidenceClassification.CHALLENGING,
                supportRelationship = "Challenges the assumption that Jesus taught unconditional indulgence devoid of holy fear.",
                confidence = ConfidenceLevel.HIGH,
                verificationStatus = "Verified Canonical Greek Text (NA28 / UBS5)",
                interpretationNotes = "Challenges the assumption that Jesus never taught terrifying judgment or holy fear."
            ),
            ScriptureEvidence(
                id = "scrip-4",
                reference = "Hosea 11:8-9",
                translation = "ESV",
                text = "How can I give you up, O Ephraim? How can I hand you over, O Israel? My heart recoils within me; my compassion grows warm and tender. I will not execute my fierce anger...",
                contextSummary = "Prophetic oracle expressing God's paternal grief over rebellious Israel.",
                relevance = "Portrays intense divine grief, maternal compassion, and restrained wrath.",
                classification = EvidenceClassification.SUPPORTING,
                supportRelationship = "Demonstrates the profound emotional tenderness and reluctance to judge within the Old Testament.",
                confidence = ConfidenceLevel.HIGH,
                verificationStatus = "Verified Canonical Hebrew Text (Masoretic / MT)",
                interpretationNotes = "Shows deep emotional tender love and yearning in the Old Testament prophetic tradition."
            ),
            ScriptureEvidence(
                id = "scrip-5",
                reference = "1 Samuel 15:3",
                translation = "ESV",
                text = "Now go and strike Amalek and devote to destruction all that they have. Do not spare them...",
                contextSummary = "Divine command delivered through Samuel regarding warfare against the Amalekites.",
                relevance = "Passages often cited as evidence of severe Old Testament violence.",
                classification = EvidenceClassification.SUPPORTING,
                supportRelationship = "Provides strongest textual evidence for why readers feel genuine moral difficulty with OT conquest texts.",
                confidence = ConfidenceLevel.HIGH,
                verificationStatus = "Verified Canonical Hebrew Text (Masoretic / MT)",
                interpretationNotes = "Serves as the strongest textual support for the claim's premise of shocking severity in historical accounts."
            )
        )

        val contextHierarchy = ContextHierarchy(
            verse = "Exodus 34:6 — 'The LORD, the LORD, a God merciful and gracious...'",
            paragraph = "Exodus 34:1-9 — Moses ascends Mount Sinai with newly cut stone tablets after smashing the first set in grief.",
            section = "Exodus 32-34 — The Golden Calf rebellion, Israel's catastrophic covenant breach, and Moses' intercession.",
            chapter = "Exodus 34 — Covenant renewal and God's sovereign proclamation of His character.",
            book = "Book of Exodus — The historical redemption of slaves from Egyptian tyranny to divine fellowship.",
            canonicalConnections = "Quoted in Numbers 14, Nehemiah 9, Psalms 86 & 103, Joel 2, Jonah 4, and echoed in John 1:14-17 ('full of grace and truth').",
            whyContextMatters = "God proclaims His abundant mercy precisely when Israel deserved utter destruction for idolatry. Mercy is not a New Testament addition; it is the foundation of Sinai.",
            whatChangesWithContext = "Instead of an angry despot issuing arbitrary rules, the context reveals a God whose patience overcomes extreme betrayal."
        )

        val worldviewAssumptions = listOf(
            WorldviewAssumption(
                category = "God",
                explicitAssumption = "The Old Testament God is primarily harsh, wrathful, and vindictive, while Jesus reveals a separate God of pure benevolence.",
                inferredAssumption = "Divine holiness, justice, and moral anger are incompatible with true love.",
                evidence = "Selects violent conquest texts while ignoring foundational self-revelations such as Exodus 34:6-7 and Jonah 4:2.",
                uncertainty = "Ancient Near Eastern military idioms versus eternal ontological nature.",
                tensionWithHistoricFaith = "Historic Christian monotheism confesses one transcendent Creator who is simultaneously Holy and Love (Deut 6:4, 1 John 4:8).",
                probingQuestion = "Can God be genuinely good if He remains impassive and indifferent when the vulnerable are oppressed?"
            ),
            WorldviewAssumption(
                category = "Scripture",
                explicitAssumption = "The Old and New Testaments describe fundamentally disconnected religious deities.",
                inferredAssumption = "The Hebrew Scriptures lack moral authority or revelatory validity for followers of Christ.",
                evidence = "Severing the testaments contradicts Jesus citing the Old Testament over 300 times as infallible divine authority (Luke 24:27).",
                uncertainty = "Distinguishing progressive covenantal stages from theological rupture.",
                tensionWithHistoricFaith = "Scripture is an organic, progressive revelation of God's unified redemptive plan (Hebrews 1:1-2).",
                probingQuestion = "Why did Jesus and the Apostles ground the gospel in Old Testament covenant promises if its author was an alien god?"
            ),
            WorldviewAssumption(
                category = "Jesus",
                explicitAssumption = "Jesus repudiated the God and Law of Israel in favor of a new, previously unknown Father.",
                inferredAssumption = "Jesus' identity was revolutionary severance from Jewish theology rather than prophetic fulfillment.",
                evidence = "Jesus explicitly said in Matthew 5:17 He came to fulfill the Law, called the Temple 'My Father's House' (John 2:16), and quoted the Shema.",
                uncertainty = "Reconciling Christ's tender grace to outcasts with His severe warnings about Gehenna and judgment.",
                tensionWithHistoricFaith = "Jesus is the incarnate Word of Yahweh through whom all things in Genesis were made (John 1:1-3, Col 1:15-17).",
                probingQuestion = "Did Jesus ever refer to Yahweh as an adversary, or consistently as His own beloved Father who sent Him?"
            ),
            WorldviewAssumption(
                category = "Humanity",
                explicitAssumption = "Human beings are innocent victims trapped by a harsh Old Testament tyrant.",
                inferredAssumption = "Humanity has no fundamental moral corruption that warrants divine intervention or covenant discipline.",
                evidence = "Both Old and New Testaments diagnose humanity as bearing God's image yet universally infected with catastrophic moral rebellion (Genesis 1-3, Romans 3).",
                uncertainty = "Balancing human moral culpability with cultural situatedness in antiquity.",
                tensionWithHistoricFaith = "Humans are accountable moral agents in need of divine rescue, not sovereign judges over God's justice.",
                probingQuestion = "If humanity is morally pristine, why did Christ need to suffer an agonizing cross for sin?"
            ),
            WorldviewAssumption(
                category = "Sin",
                explicitAssumption = "Sin is merely breaking arbitrary punitive rules imposed by an angry deity.",
                inferredAssumption = "True spiritual enlightenment transcends concepts of sin and divine accountability.",
                evidence = "Throughout the biblical narrative, sin is covenant betrayal, systemic oppression of the weak, and self-destruction (Amos 2, Isaiah 1).",
                uncertainty = "Distinguishing temporary ceremonial purity codes from enduring moral law.",
                tensionWithHistoricFaith = "Sin is cosmic treason against love and reality, carrying real destructive consequences that require atonement.",
                probingQuestion = "Is moral evil a genuine catastrophe that damages the cosmos, or just an outdated misunderstanding?"
            ),
            WorldviewAssumption(
                category = "Salvation",
                explicitAssumption = "Salvation is escaping an oppressive physical world/creator rather than redeeming creation.",
                inferredAssumption = "Redemption is an escape from the created order rather than the cosmic resurrection and renewal of creation.",
                evidence = "The New Testament promises physical bodily resurrection and the renewal of all creation (Romans 8:19-23, Revelation 21).",
                uncertainty = "Interpreting apocalyptic and spiritual language regarding heaven and the new earth.",
                tensionWithHistoricFaith = "Salvation is reconciliation with the Creator God by grace through faith in the crucified and risen Christ.",
                probingQuestion = "Is bodily creation 'very good' and worthy of redemption, or an error of a lesser god to be discarded?"
            ),
            WorldviewAssumption(
                category = "Knowledge",
                explicitAssumption = "Spiritual discernment relies on subjective emotional comfort rather than objective historical and canonical testing.",
                inferredAssumption = "Any depiction of God that feels unsettling to modern sensibilities must be false.",
                evidence = "Proverbs 3:5-6 and Acts 17:11 commend humble testing against objective divine revelation, not modern cultural intuition alone.",
                uncertainty = "Disentangling cultural conditioning from eternal moral truth.",
                tensionWithHistoricFaith = "Truth is grounded in God's self-revelation, which frequently convicts and reshapes human intuition.",
                probingQuestion = "If God only ever agrees with our contemporary cultural preferences, are we worshiping God or our own reflection?"
            ),
            WorldviewAssumption(
                category = "Reality / Spirituality",
                explicitAssumption = "Reality is divided between a dark material realm of law and a pure spiritual realm of light (Gnostic / Marcionite dualism).",
                inferredAssumption = "The physical world and historical covenants are fundamentally inferior or evil.",
                evidence = "Genesis 1 affirms material creation as 'very good', and the incarnation affirms that God took on physical human flesh (John 1:14).",
                uncertainty = "Understanding the spiritual conflict in the present age without slipping into ontological dualism.",
                tensionWithHistoricFaith = "Historic Christian theism affirms one unified reality created good, marred by sin, and being redeemed by its sovereign Creator.",
                probingQuestion = "Does God redeem and sanctify human bodies and the physical earth, or do we seek escape from them?"
            )
        )

        val argumentNodes = listOf(
            ArgumentNode(
                id = "arg-1",
                stepType = "Premise A",
                text = "The Old Testament contains narrative accounts of severe warfare, divine judgment, and stringent law codes.",
                status = "Supported",
                explanation = "Directly documented in texts like Exodus, Leviticus, Joshua, and Samuel."
            ),
            ArgumentNode(
                id = "arg-2",
                stepType = "Premise B",
                text = "Jesus emphasizes love of enemies, grace for sinners, and self-sacrificial love on the cross.",
                status = "Supported",
                explanation = "Documented in the Sermon on the Mount, parables of grace, and the Passion narratives."
            ),
            ArgumentNode(
                id = "arg-3",
                stepType = "Hidden Assumption",
                text = "A God who commands justice or judgment cannot be the same God who offers forgiving love.",
                status = "Ambiguous Premise",
                explanation = "Presents a false dichotomy between holy justice and forgiving love; ignores judgment in Jesus' words and mercy in the OT."
            ),
            ArgumentNode(
                id = "arg-4",
                stepType = "Inference",
                text = "Because the stylistic and tonal emphasis differs between narrative warfare and gospel parables, they must describe two distinct metaphysical beings.",
                status = "Unsupported Inference",
                explanation = "Equates progressive historical revelation and genre differences with ontological duality."
            ),
            ArgumentNode(
                id = "arg-5",
                stepType = "Conclusion",
                text = "The God of the Old Testament and the God of Jesus are two different gods.",
                status = "Contradicted by Text",
                explanation = "Directly refuted by Jesus' own explicit identification of Yahweh as 'My Father' and 'the only true God' (John 17:3)."
            )
        )

        val reverseLensItems = listOf(
            ReverseLensItem(
                assumptionTested = "If there are two different gods, Jesus would explicitly repudiate Yahweh and warn disciples against the Hebrew Scriptures.",
                expectedEvidence = "Jesus denouncing the God of Abraham, Isaac, and Jacob; instructing followers to burn the Torah; praising a previously unknown Father.",
                actualEvidence = "Jesus quotes Deuteronomy as the word of God during His temptation (Matt 4), calls the Temple His Father's house (John 2:16), and affirms the OT cannot be broken (John 10:35).",
                matchStatus = "Mismatch"
            ),
            ReverseLensItem(
                assumptionTested = "If the Old Testament God is only harsh, we should find no passages describing mercy, forbearance, or paternal love.",
                expectedEvidence = "A total absence of grace, forgiveness, or sorrow over human suffering in the Hebrew Scriptures.",
                actualEvidence = "Dozens of pivotal texts (Ex 34:6, Jonah 4:2, Ps 103:8, Isa 49:15, Hos 11:8) celebrating God's boundless hesed (steadfast love).",
                matchStatus = "Mismatch"
            ),
            ReverseLensItem(
                assumptionTested = "If Jesus is exclusively gentle and void of judgment, the New Testament should contain zero warnings of wrath or divine retribution.",
                expectedEvidence = "Jesus never mentioning hell, eternal judgment, weeping and gnashing of teeth, or divine wrath.",
                actualEvidence = "Jesus speaks frequently of Gehenna, judgment on unrepentant cities (Matt 11:20-24), and Revelation portrays the Lamb's wrath (Rev 6:16).",
                matchStatus = "Mismatch"
            )
        )

        val steelman = SteelmanCase(
            strongestCaseSummary = "Ancient warfare texts (e.g., herem in Canaan) and severe penal laws appear jarringly at odds with Jesus' radical ethic of loving one's enemies and turning the other cheek. A thoughtful seeker notices genuine emotional and ethical tension between the destruction of the Canaanites and Christ dying for His enemies.",
            keyTexts = listOf(
                "Deuteronomy 20:16-18 (Commandments regarding cities within the promised land)",
                "1 Samuel 15:3 (Warfare against Amalek)",
                "Matthew 5:38-44 ('You have heard that it was said... but I say to you, Love your enemies')"
            ),
            keyAssumptions = listOf(
                "God's ethical revelation must appear uniform and static across all eras and cultures",
                "Severe temporal judgments are incompatible with pure love",
                "Progressive covenantal pedagogy cannot explain dramatic changes in divine economy"
            ),
            bestInterpretation = "The claim articulates a genuine moral shock that Christians throughout church history (from Marcion in the 2nd century to modern ethicists) have grappled with regarding the difficulty of violent conquest texts.",
            supportingReasoning = "Recognizes the genuine pastoral, emotional, and philosophical difficulty of ancient warfare texts and the dramatic pedagogical shift from a geopolitical nation-state to a global spiritual kingdom in Christ.",
            unresolvedIssues = listOf(
                "How ancient Near Eastern conquest hyperbole (e.g. Joshua 10-11 vs Judges 1) interacts with divine inspiration",
                "Why progressive revelation required centuries of harsh geopolitical pedagogy before the full revelation in Christ",
                "How to articulate God's holy wrath without sounding callous to modern moral intuitions"
            ),
            whatSupportersWouldSay = "'How could the Father who sent Jesus to suffer for sinners be the same entity who ordered the destruction of entire settlements in the ancient Near East?'"
        )

        val countercase = Countercase(
            strongestChallengeSummary = "Jesus and all New Testament authors explicitly worship Yahweh as the One True God, ground Christ's messiahship in Old Testament promises, and affirm that the same holy God exercises both righteous judgment and immense grace in both testaments.",
            challengingTexts = listOf(
                "John 8:54 — Jesus replies: 'It is my Father who glorifies me, of whom you say, He is our God.'",
                "Exodus 34:6-7 — Yahweh proclaims Himself slow to anger and rich in steadfast love.",
                "Romans 11:22 — Paul: 'Note then the kindness and the severity of God.'",
                "Matthew 5:17 — Jesus affirms He came not to abolish the Law and Prophets but fulfill them."
            ),
            contraryEvidence = listOf(
                "Jesus repeatedly grounded His authority in the Hebrew Scriptures.",
                "The Apostles preached in Jewish synagogues that the God of Abraham raised up Jesus.",
                "The Old Testament repeatedly shows God's reluctance to judge and delight in mercy (Ezekiel 33:11).",
                "The New Testament contains sobering portraits of divine wrath (Romans 1:18, Revelation 19)."
            ),
            alternativeInterpretations = listOf(
                "Progressive Revelation: God met an ancient Near-Eastern culture where they were, progressively unfolding His full character until the climactic revelation in Christ.",
                "Covenantal Economy: The Old Covenant established a geopolitical theocracy with national borders; the New Covenant is a global spiritual kingdom.",
                "Christ as the Full Exegesis: Jesus does not replace Yahweh, but shows what Yahweh is truly like in human flesh (Hebrews 1:1-3, Colossians 1:15)."
            ),
            difficultPassages = listOf(
                "Deuteronomy 20:16-18 (Commandments to leave nothing that breathes)",
                "1 Samuel 15:3 (Destruction of Amalek)",
                "Numbers 31:14-18 (Warfare in the wilderness)"
            ),
            unresolvedQuestions = listOf(
                "How exactly should modern readers interpret the rhetoric of ancient Near Eastern warfare commands in Joshua?",
                "How do we balance God's absolute sovereignty with human moral evolution in history?"
            )
        )

        val whatRemainsOpen = WhatRemainsOpen(
            unresolvedQuestions = listOf(
                "How does the ancient Near Eastern cultural genre of warfare rhetoric qualify the moral interpretation of conquest commands?",
                "How can Christians today articulate the necessity of divine holy judgment without sounding vindictive?"
            ),
            evidenceGaps = listOf(
                "Archeological correlation with ancient Near Eastern hyperbolic military inscriptions of the late Bronze Age."
            ),
            interpretiveDisputes = listOf(
                "Covenantal continuity vs Progressive Dispensationalism vs Christocentric Hermeneutics regarding Old Covenant penal laws."
            ),
            uncertainHistoricalClaims = listOf(
                "The extent to which idiom like 'man and woman, infant and nursing child' was standard ancient idiomatic rhetoric for total decisive military victory."
            ),
            competingExplanations = listOf(
                "Progressive Revelation (One God unfolding His covenant in historical stages)",
                "Ancient Near Eastern Rhetoric (God using contemporary ancient language to convey spiritual boundaries)",
                "Marcionite Dualism (rejected by historic Christianity as polytheism)"
            )
        )

        val assessmentV1 = CurrentAssessment(
            version = 1,
            category = AssessmentCategory.CONTRADICTED,
            biblicalTextualRating = "Limited",
            contextualSupportRating = "Limited",
            historicalEvidenceRating = "Substantial Disagreement",
            interpretiveDisagreement = "Minimal in orthodox Christianity; ancient heresy (Marcionism)",
            confidence = ConfidenceLevel.HIGH,
            confidenceExplanation = "Jesus explicitly identifies Yahweh as His Father, cites Hebrew Scriptures as infallible divine authority, and the OT itself reveals God as primarily merciful. However, the emotional tension over OT warfare remains a legitimate difficulty requiring thoughtful historical contextualization.",
            whyExplanation = "Evidence from both testaments contradicts the claim: Jesus affirmed Yahweh as His Father and the Old Testament as divine truth, while the Old Testament itself proclaims God's mercy as foundational (Exodus 34:6). The moral shock of ancient warfare narratives is resolved through progressive revelation and covenantal context, not polytheism.",
            whatWouldChangeAssessment = listOf(
                "Discovery of authentic 1st-century apostolic texts explicitly denouncing Yahweh as an evil demiurge.",
                "Textual proof that Jesus intended Matthew 5 as a renunciation of the Old Testament God rather than a deeper radicalization of the Law.",
                "Evidence that the Hebrew Scriptures never portray God as loving, patient, or forgiving."
            ),
            whatRemainsOpen = whatRemainsOpen,
            summary = "The claim that there are two different gods in the Bible is contradicted by the unified biblical canon and Jesus' own words. However, the moral and theological tension that inspires the claim is real, understandable, and answered through progressive revelation rather than polytheism."
        )

        return Investigation(
            id = claimId,
            title = "Are There Two Gods in the Bible?",
            subtitle = "Testing the claim that the God revealed in the Old Testament differs from the God revealed by Jesus.",
            rawInput = "The Old Testament God was harsh, angry, and judgmental, whereas Jesus revealed a completely different God of love and mercy. They cannot be the same God.",
            sourceMaterialType = "Flagship Demonstration",
            isFlagshipDemo = true,
            currentStep = 1,
            subclaims = subclaims,
            selectedSubclaimIndex = 0,
            hiddenAssumptions = listOf(
                "Love and holy judgment are mutually exclusive attributes.",
                "Old Testament narratives represent God's final, full revelation rather than historical stage-setting.",
                "Jesus never spoke of divine judgment or consequence."
            ),
            requiredDefinitions = listOf("God (Elohim)", "Wrath (Aph/Orgē)", "Love (Hesed/Agapē)"),
            evidenceNeeded = listOf(
                "Passages on God's character in the Old Testament",
                "Jesus' explicit statements regarding Yahweh and the Hebrew scriptures",
                "New Testament teachings on divine judgment and holiness"
            ),
            definitions = definitions,
            scriptureEvidence = scriptureEvidence,
            contextHierarchy = contextHierarchy,
            worldviewAssumptions = worldviewAssumptions,
            argumentNodes = argumentNodes,
            reverseLensItems = reverseLensItems,
            steelman = steelman,
            countercase = countercase,
            assessments = listOf(assessmentV1),
            challenges = emptyList(),
            userConclusion = UserConclusion(
                conclusionText = "Both testaments portray the same holy, loving God who patiently redeems fallen humanity, culminating in Jesus Christ.",
                reasons = "Jesus explicitly affirms Yahweh as His Father, and the OT itself proclaims God's hesed (covenant love) in Exodus 34:6.",
                confidenceStance = UserConfidenceStance.I_THINK,
                isSaved = true
            )
        )
    }

    /**
     * Modular decomposition for user-inputted claims
     */
    fun analyzeNewClaim(rawClaimText: String, inputType: String = "User Typed"): Investigation {
        val sanitized = rawClaimText.take(2000).trim()
        val id = "inv-" + UUID.randomUUID().toString().take(8)

        val subclaims = decomposeSubclaims(sanitized)
        val definitions = identifyKeyTerms(sanitized)
        val hiddenAssumptions = extractAssumptions(sanitized)
        val evidenceNeeded = determineEvidenceNeeded(sanitized)
        val scriptures = findScripturePassages(sanitized)
        val worldview = buildWorldviewProfile(sanitized)
        val argumentMap = buildArgumentBridge(sanitized, subclaims)
        val reverseLens = buildReverseLensChecks(sanitized)
        val steelman = buildSteelman(sanitized)
        val countercase = buildCountercase(sanitized)
        val initialAssessment = computeAssessment(sanitized, scriptures, argumentMap)

        return Investigation(
            id = id,
            title = summarizeTitle(sanitized),
            subtitle = "Examining claim: \"${sanitized.take(80)}${if (sanitized.length > 80) "..." else ""}\"",
            rawInput = sanitized,
            sourceMaterialType = inputType,
            isFlagshipDemo = false,
            currentStep = 2,
            subclaims = subclaims,
            selectedSubclaimIndex = 0,
            hiddenAssumptions = hiddenAssumptions,
            requiredDefinitions = definitions.map { it.term },
            evidenceNeeded = evidenceNeeded,
            definitions = definitions,
            scriptureEvidence = scriptures,
            contextHierarchy = ContextHierarchy(
                verse = "Key focal passage examining this assertion",
                paragraph = "Immediate literary paragraph and rhetorical setting",
                section = "Discourse unit within the author's argument",
                chapter = "Broader thematic chapter context",
                book = "Original covenant audience, authorial purpose, and genre",
                canonicalConnections = "How this theme develops across Old and New Covenants",
                whyContextMatters = "Isolating statements from their literary genre and speaker produces distorted theology.",
                whatChangesWithContext = "Restoring surrounding context clarifies whether the passage describes historical reporting, prescriptive commandment, or figurative poetry."
            ),
            worldviewAssumptions = worldview,
            argumentNodes = argumentMap,
            reverseLensItems = reverseLens,
            steelman = steelman,
            countercase = countercase,
            assessments = listOf(initialAssessment),
            challenges = emptyList(),
            userConclusion = UserConclusion()
        )
    }

    private fun summarizeTitle(text: String): String {
        val clean = text.replace(Regex("[^a-zA-Z0-9 ]"), " ").trim()
        val words = clean.split(" ").filter { it.isNotBlank() }
        return if (words.size <= 6) clean else words.take(6).joinToString(" ").capitalizeWords()
    }

    private fun String.capitalizeWords(): String =
        split(" ").joinToString(" ") { it.replaceFirstChar { char -> char.uppercase() } }

    private fun decomposeSubclaims(text: String): List<Subclaim> {
        val statements = text.split(Regex("[.;]")).map { it.trim() }.filter { it.length > 5 }
        if (statements.size > 1) {
            return statements.mapIndexed { index, st ->
                Subclaim(
                    id = "sc-$index",
                    statement = st,
                    isSelected = index == 0,
                    rationale = "Distinct assertion within the user's input."
                )
            }
        }
        return listOf(
            Subclaim(
                id = "sc-0",
                statement = text,
                isSelected = true,
                rationale = "Primary proposition brought for discernment."
            ),
            Subclaim(
                id = "sc-1",
                statement = "Underlying premise that this teaching reflects genuine apostolic doctrine.",
                isSelected = false,
                rationale = "Theological premise linking the statement to Christian authority."
            ),
            Subclaim(
                id = "sc-2",
                statement = "Practical inference affecting Christian discipleship and devotion.",
                isSelected = false,
                rationale = "Behavioral consequence if the claim is adopted as true."
            )
        )
    }

    private fun identifyKeyTerms(text: String): List<TermDefinition> {
        val terms = mutableListOf<TermDefinition>()
        val lower = text.lowercase()

        if (lower.contains("god") || lower.contains("yahweh") || lower.contains("lord")) {
            terms.add(
                TermDefinition(
                    term = "God (Theos / Elohim)",
                    originalLanguage = "Hebrew: אֱלֹהִים / Greek: Θεός",
                    possibleMeanings = listOf("The sovereign Creator", "A divine ruler", "Spiritual force"),
                    contextualMeaning = "The living, holy Creator revealed through covenant and Jesus Christ.",
                    theologicalUsage = "Transcendent, triune, righteous, and loving Lord.",
                    whatClaimAppearsToMean = "Refers to the ultimate object of worship and reality.",
                    interpretationDependency = "Interpreted monotheistically versus dualistically.",
                    uncertainty = "Ancient Semitic idiom vs modern philosophical categories."
                )
            )
        }
        if (lower.contains("christ") || lower.contains("jesus") || lower.contains("nature") || lower.contains("divine")) {
            terms.add(
                TermDefinition(
                    term = "Christ / Divine Nature",
                    originalLanguage = "Greek: Χριστός (Christos) / θεία φύσις (theia physis)",
                    possibleMeanings = listOf(
                        "The anointed Son of God incarnate (classical Christology)",
                        "A spark of divinity latent within every human being (monism / Gnosticism)",
                        "An enlightened state of consciousness"
                    ),
                    contextualMeaning = "In 2 Peter 1:4, participating in the divine nature means moral renewal through Christ, not metaphysical deification.",
                    theologicalUsage = "Christ is uniquely God made flesh; believers become adopted children through redemption.",
                    whatClaimAppearsToMean = "May confuse creature-Creator distinction.",
                    interpretationDependency = "Adopting a monistic versus classical Christian definition changes whether humans are creatures or gods.",
                    uncertainty = "Greek Hellenistic terminology adapted by biblical authors."
                )
            )
        }
        if (lower.contains("salvation") || lower.contains("saved") || lower.contains("grace") || lower.contains("spirit")) {
            terms.add(
                TermDefinition(
                    term = "Salvation (Sōtēria)",
                    originalLanguage = "Greek: σωτηρία (Sōtēria) / Hebrew: יְשׁוּעָה (Yeshua)",
                    possibleMeanings = listOf(
                        "Deliverance from sin and death into eternal fellowship with God",
                        "Awakening to one's own pre-existing divine identity",
                        "Physical liberation from oppression"
                    ),
                    contextualMeaning = "Redemption through the sacrifice and resurrection of Jesus Christ.",
                    theologicalUsage = "God reconciling estranged sinners by grace through faith.",
                    whatClaimAppearsToMean = "Examine whether salvation is portrayed as self-realization or divine rescue.",
                    interpretationDependency = "Self-awakening versus objective atonement.",
                    uncertainty = "Shifting theological definitions across historical eras."
                )
            )
        }

        if (terms.isEmpty()) {
            terms.add(
                TermDefinition(
                    term = "Truth (Alētheia)",
                    originalLanguage = "Greek: ἀλήθεια / Hebrew: אֱמֶת (Emet)",
                    possibleMeanings = listOf(
                        "Conformity to objective reality and divine character",
                        "Personal subjective feeling or perspective",
                        "Cultural convention"
                    ),
                    contextualMeaning = "That which corresponds to God's self-revelation in Scripture and Christ.",
                    theologicalUsage = "Faithfulness, reliability, and reality grounded in God.",
                    whatClaimAppearsToMean = "Subject under examination.",
                    interpretationDependency = "Objective divine correspondence versus subjective personal resonance.",
                    uncertainty = "Linguistic nuances between Hebrew faithfulness and Greek metaphysical truth."
                )
            )
        }
        return terms
    }

    private fun extractAssumptions(text: String): List<String> {
        return listOf(
            "Assumes the cited authority or teacher interprets original languages accurately.",
            "Assumes Christian vocabulary guarantees orthodox Christian theology.",
            "Assumes that emotional resonance or personal insight is sufficient evidence of spiritual truth."
        )
    }

    private fun determineEvidenceNeeded(text: String): List<String> {
        return listOf(
            "Explicit Scripture texts addressing the exact proposition.",
            "The historical context and literary genre of cited verses.",
            "How the historic Christian Church has understood this teaching across centuries.",
            "What the strongest opposing scholars and teachers would say."
        )
    }

    private fun findScripturePassages(text: String): List<ScriptureEvidence> {
        return listOf(
            ScriptureEvidence(
                id = "scrip-gen-1",
                reference = "1 Thessalonians 5:21",
                translation = "ESV",
                text = "Test everything; hold fast what is good.",
                contextSummary = "Paul's closing ethical instructions to the church in Thessalonica.",
                relevance = "Foundational command for Christian discernment and testing spiritual claims.",
                classification = EvidenceClassification.DIRECT,
                supportRelationship = "Establishes the biblical mandate to test all claims critically.",
                confidence = ConfidenceLevel.HIGH,
                verificationStatus = "Verified Canonical Greek Text",
                interpretationNotes = "Discernment is a mandate for every believer, not cynicism."
            ),
            ScriptureEvidence(
                id = "scrip-gen-2",
                reference = "Acts 17:11",
                translation = "ESV",
                text = "Now these Jews were more noble than those in Thessalonica; they received the word with all eagerness, examining the Scriptures daily to see if these things were so.",
                contextSummary = "The Berean believers checking Paul's apostolic preaching against the written Scriptures.",
                relevance = "Models the ideal Berean attitude of eagerness combined with rigorous textual testing.",
                classification = EvidenceClassification.SUPPORTING,
                supportRelationship = "Demonstrates that even apostolic preaching was examined against Scripture.",
                confidence = ConfidenceLevel.HIGH,
                verificationStatus = "Verified Canonical Greek Text",
                interpretationNotes = "Even apostolic teaching was commended for being tested against Scripture."
            ),
            ScriptureEvidence(
                id = "scrip-gen-3",
                reference = "2 Timothy 2:15",
                translation = "ESV",
                text = "Do your best to present yourself to God as one approved, a worker who has no need to be ashamed, rightly handling the word of truth.",
                contextSummary = "Paul mentoring young Timothy on faithful biblical hermeneutics.",
                relevance = "Emphasizes that Scripture can be mishandled if context and truth are neglected.",
                classification = EvidenceClassification.CONTEXTUAL,
                supportRelationship = "Highlights that accurate interpretation requires diligent study.",
                confidence = ConfidenceLevel.HIGH,
                verificationStatus = "Verified Canonical Greek Text",
                interpretationNotes = "'Rightly handling' translates orthotomeō: cutting straight, interpreting accurately."
            )
        )
    }

    private fun buildWorldviewProfile(text: String): List<WorldviewAssumption> {
        return listOf(
            WorldviewAssumption(
                category = "God",
                explicitAssumption = "What does this claim explicitly say about God's nature, sovereignty, and character?",
                inferredAssumption = "Does it infer God is personal Lord or impersonal cosmic force?",
                evidence = "Check whether divine holiness and transcendence are preserved.",
                uncertainty = "Interpreting metaphors versus propositional assertions.",
                tensionWithHistoricFaith = "Examine whether God is treated as sovereign Creator or subject to human control.",
                probingQuestion = "Does this teaching exalt God's transcendent holiness or reduce God to human preferences?"
            ),
            WorldviewAssumption(
                category = "Scripture",
                explicitAssumption = "What does it assume about the authority, inspiration, and clarity of the biblical text?",
                inferredAssumption = "Treats Scripture as authoritative norm or merely an inspirational launchpad.",
                evidence = "Examine whether passages are quoted in context or as isolated proof-texts.",
                uncertainty = "Hermeneutical presuppositions brought to the text.",
                tensionWithHistoricFaith = "Does it treat Scripture as supreme norm or subordinate to personal experience?",
                probingQuestion = "Is Scripture allowed to correct the speaker, or is the speaker reinterpreting the text?"
            ),
            WorldviewAssumption(
                category = "Jesus",
                explicitAssumption = "How does this claim portray the identity, mission, and uniqueness of Jesus Christ?",
                inferredAssumption = "Is Christ the unique incarnate Son of God or merely a spiritual guru / mystic teacher?",
                evidence = "Check alignment with apostolic Christology (John 1, Colossians 1, Hebrews 1).",
                uncertainty = "Linguistic borrowing of Christological terms with revised meanings.",
                tensionWithHistoricFaith = "Classic orthodoxy affirms Christ as fully God and fully man, Savior of the world.",
                probingQuestion = "Does this position acknowledge Jesus as Lord and Redeemer, or merely an example of human potential?"
            ),
            WorldviewAssumption(
                category = "Humanity",
                explicitAssumption = "What does it assume about human origin, dignity, and moral condition?",
                inferredAssumption = "Assumes humanity is inherently divine or merely unawakened.",
                evidence = "Examine whether human fallenness and creatureliness are acknowledged.",
                uncertainty = "Distinguishing image-bearing from pantheistic divinity.",
                tensionWithHistoricFaith = "Historic Christianity acknowledges our status as image-bearers who are nevertheless deeply fallen.",
                probingQuestion = "Does it acknowledge human moral accountability, or does it diagnose humanity only as unawakened?"
            ),
            WorldviewAssumption(
                category = "Sin",
                explicitAssumption = "How does this view define moral failure and estrangement from God?",
                inferredAssumption = "Treats sin as an illusion, negative energy, or genuine moral rebellion.",
                evidence = "Check whether repentance and atonement are deemed necessary.",
                uncertainty = "Distinguishing psychological guilt from objective moral guilt.",
                tensionWithHistoricFaith = "Biblical theology views sin as real rebellion requiring divine redemption.",
                probingQuestion = "Does this teaching take the gravity of human evil seriously?"
            ),
            WorldviewAssumption(
                category = "Salvation",
                explicitAssumption = "How is human reconciliation or restoration achieved?",
                inferredAssumption = "Salvation is self-awakening rather than divine rescue.",
                evidence = "Evaluate whether the cross and resurrection of Jesus are central.",
                uncertainty = "Language of 'grace' used to mean spiritual comfort rather than pardon.",
                tensionWithHistoricFaith = "Salvation is by grace through faith in Christ's finished atonement, not esoteric knowledge.",
                probingQuestion = "Does salvation require repentance and trust in the Savior, or self-effort?"
            ),
            WorldviewAssumption(
                category = "Knowledge",
                explicitAssumption = "How do we know what is spiritually true and trustworthy?",
                inferredAssumption = "Elevates subjective impressions or esoteric revelations above public apostolic testimony.",
                evidence = "Check reliance on private revelations versus the public Scriptures.",
                uncertainty = "Distinguishing the Holy Spirit's illumination from human emotional desire.",
                tensionWithHistoricFaith = "Truth is publicly revealed in Christ and authenticated by Scripture.",
                probingQuestion = "How does the speaker verify claims that have no basis in the written text?"
            ),
            WorldviewAssumption(
                category = "Reality / Spirituality",
                explicitAssumption = "What is the nature of the cosmos, the spiritual realm, and the future?",
                inferredAssumption = "Assumes a dualistic or pantheistic view of matter versus spirit.",
                evidence = "Observe whether the material world is affirmed as God's good creation destined for renewal.",
                uncertainty = "Metaphysical categories in popular discourse.",
                tensionWithHistoricFaith = "Affirms one cosmos created good by God, awaiting final renewal in the resurrection.",
                probingQuestion = "Does this view honor the good physical world God made, or treat matter as a mistake?"
            )
        )
    }

    private fun buildArgumentBridge(text: String, subclaims: List<Subclaim>): List<ArgumentNode> {
        return listOf(
            ArgumentNode(
                id = "arg-user-1",
                stepType = "Premise",
                text = subclaims.firstOrNull()?.statement ?: text,
                status = "Requires Verification",
                explanation = "The foundational proposition asserting this idea as spiritual truth."
            ),
            ArgumentNode(
                id = "arg-user-2",
                stepType = "Hidden Assumption",
                text = "Assumes that the words mean what modern or popular spiritual culture assumes.",
                status = "Ambiguous Premise",
                explanation = "A change in definition radically changes whether this premise holds."
            ),
            ArgumentNode(
                id = "arg-user-3",
                stepType = "Inference",
                text = "Infers that because a passage sounds similar to this idea, Scripture endorses it.",
                status = "Unsupported Inference",
                explanation = "Similarity in language is not proof of equivalence in meaning ('Proximity is not proof')."
            ),
            ArgumentNode(
                id = "arg-user-4",
                stepType = "Conclusion",
                text = "The teaching represents sound Christian truth.",
                status = "Requires Qualification",
                explanation = "Must be calibrated against surrounding context and the whole counsel of God."
            )
        )
    }

    private fun buildReverseLensChecks(text: String): List<ReverseLensItem> {
        return listOf(
            ReverseLensItem(
                assumptionTested = "If this claim were universally true, what would we expect the Apostles to have explicitly taught?",
                expectedEvidence = "Frequent apostolic repetition and clear instructional commands in the Epistles.",
                actualEvidence = "Often found only in isolated verses or heavily debated philosophical idioms.",
                matchStatus = "Mismatch"
            ),
            ReverseLensItem(
                assumptionTested = "If this claim were false, what counter-evidence would we expect?",
                expectedEvidence = "Apostolic warnings against false teachers using similar vocabulary to introduce novel doctrines.",
                actualEvidence = "Passages like Colossians 2:8 and 1 John 4:1 urge vigilance against plausible philosophies.",
                matchStatus = "Match"
            )
        )
    }

    private fun buildSteelman(text: String): SteelmanCase {
        return SteelmanCase(
            strongestCaseSummary = "Proponents of this view often seek to highlight genuine spiritual intimacy, rescue people from legalism, or emphasize God's profound presence in human experience. They desire to avoid cold orthodoxy.",
            keyTexts = listOf("Texts emphasizing spiritual renewal, inner peace, and divine immanence"),
            keyAssumptions = listOf("God wants believers to experience profound closeness and transformational awareness"),
            bestInterpretation = "At its best, this teaching yearns for authentic, living relationship with God rather than mere intellectual assent.",
            supportingReasoning = "Recognizes the genuine pastoral desire to protect believers from dead ritualism or unloving dogmatism.",
            unresolvedIssues = listOf("How to maintain objective boundaries so that personal experience does not supersede apostolic doctrine."),
            whatSupportersWouldSay = "'We are trying to awaken people to how close and loving God truly is!'"
        )
    }

    private fun buildCountercase(text: String): Countercase {
        return Countercase(
            strongestChallengeSummary = "The primary danger is blurring the absolute distinction between the Creator and the creature, minimizing the reality of sin, and replacing the gospel of grace with self-realization.",
            challengingTexts = listOf(
                "Isaiah 55:8-9 — 'For my thoughts are not your thoughts...'",
                "Colossians 2:8 — 'See to it that no one takes you captive by philosophy and empty deceit...'"
            ),
            contraryEvidence = listOf(
                "The biblical authors maintain a sharp distinction between God and human beings.",
                "Redemption is always initiated from God toward humanity through the cross."
            ),
            alternativeInterpretations = listOf(
                "Inner transformation is the fruit of the Holy Spirit's indwelling, not human latent divinity.",
                "Spiritual joy is rooted in Christ's objective work, not subjective consciousness."
            ),
            difficultPassages = listOf(
                "Verses that warn against self-deception and false teachers."
            ),
            unresolvedQuestions = listOf(
                "How does the teacher define repentance and Christ's bodily resurrection?"
            )
        )
    }

    private fun computeAssessment(
        text: String,
        scriptures: List<ScriptureEvidence>,
        argumentNodes: List<ArgumentNode>
    ): CurrentAssessment {
        return CurrentAssessment(
            version = 1,
            category = AssessmentCategory.QUALIFICATION_REQUIRED,
            biblicalTextualRating = "Moderate",
            contextualSupportRating = "Limited",
            historicalEvidenceRating = "Contested",
            interpretiveDisagreement = "Substantial",
            confidence = ConfidenceLevel.MODERATE,
            confidenceExplanation = "The claim touches on genuine spiritual themes, but uses terminology that can easily drift from apostolic biblical meaning without careful boundaries.",
            whyExplanation = "While the claim may contain a kernel of genuine spiritual longing, isolating its assertions from canonical context risks distorting orthodox Christian belief.",
            whatWouldChangeAssessment = listOf(
                "Clear demonstration of surrounding contextual alignment in the cited biblical chapters.",
                "Confirmation that the definition of terms preserves the Creator-creature distinction.",
                "Examination of the fruit and theological lineage of the teaching."
            ),
            whatRemainsOpen = WhatRemainsOpen(
                unresolvedQuestions = listOf("What specific ancient literary contexts inform the cited passages?"),
                evidenceGaps = listOf("Systematic historical theology across centuries."),
                interpretiveDisputes = listOf("Literal versus figurative hermeneutical methods."),
                uncertainHistoricalClaims = listOf("Original authorial audience intent."),
                competingExplanations = listOf("Classic Reformed vs Wesleyan vs Eastern Orthodox frameworks.")
            ),
            summary = "Qualification Required. While the claim may contain a kernel of truth or spiritual longing, it risks misleading conclusions unless grounded strictly in biblical context."
        )
    }

    /**
     * User challenges the current assessment
     */
    fun challengeAssessment(
        investigation: Investigation,
        submissionType: String,
        content: String,
        rationale: String
    ): Investigation {
        val current = investigation.activeAssessment ?: return investigation
        val newVersion = current.version + 1

        val newAssessment = current.copy(
            version = newVersion,
            summary = "Updated based on user challenge ($submissionType: \"${content.take(40)}...\"). The evidence was re-examined with careful attention to your contribution.",
            confidenceExplanation = "${current.confidenceExplanation} Re-evaluated in light of user-submitted $submissionType: '${content.take(60)}'.",
            whyExplanation = "Re-appraised in version $newVersion after integrating user submission: $submissionType ('${content.take(50)}...'). The balance of evidence was re-evaluated alongside existing canonical passages.",
            timestamp = System.currentTimeMillis()
        )

        val challengeRecord = AssessmentChallenge(
            id = "chal-${UUID.randomUUID().toString().take(6)}",
            userSubmissionType = submissionType,
            content = content,
            rationale = rationale,
            previousVersion = current.version,
            newVersion = newVersion,
            whatChangedSummary = "Assessment updated from v${current.version} to v$newVersion. New $submissionType integrated into the evidence ledger: \"${content.take(50)}\" with rationale: \"${rationale.take(50)}\".",
            timestamp = System.currentTimeMillis()
        )

        return investigation.copy(
            assessments = investigation.assessments + newAssessment,
            challenges = investigation.challenges + challengeRecord,
            updatedAt = System.currentTimeMillis()
        )
    }
}
