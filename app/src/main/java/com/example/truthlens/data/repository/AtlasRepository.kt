package com.example.truthlens.data.repository

import com.example.truthlens.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AtlasRepository {

    private val _nodes = MutableStateFlow<List<AtlasNode>>(
        listOf(
            // 1. GOD
            AtlasNode(
                id = "node-god",
                name = "God",
                category = "Theology Proper",
                summary = "The uncreated, self-existent, personal Creator and Sustainer of all reality, transcendent beyond creation yet intimately immanent.",
                keyTerms = listOf("Creator-creature distinction", "Aseity", "Holy", "Sovereign", "Omniscience", "Immanence"),
                originBackground = "Self-revealed through creation and historical covenant, beginning with the Patriarchs (Abraham, Isaac, Jacob) and the Exodus under Moses.",
                howUsedToday = "In modern secular and wellness culture, often diluted into a vague higher power, cosmic energy, or moralistic ideal.",
                christianTheologicalMeaning = "The triune Lord who created the cosmos ex nihilo, governs history, and redeems fallen humanity through Jesus Christ.",
                similarities = listOf(
                    "Acknowledges ultimate reality transcending the physical universe",
                    "Regarded as the source of life, order, and morality"
                ),
                differences = listOf(
                    "Radically distinct from creation (historic Christian theism rejects pantheism and panentheism)",
                    "Personal, morally holy, and capable of covenant relationship rather than an impersonal energetic field"
                ),
                historicalEvidenceSummary = "Anchored in ancient Hebrew monotheism (Deut 6:4), unique among Near Eastern polytheistic empires.",
                contestedQuestions = listOf(
                    "The problem of evil and suffering in creation",
                    "How divine sovereignty harmonizes with human moral accountability"
                ),
                sources = listOf(
                    "Genesis 1:1; Isaiah 45:5-7; Acts 17:24-28",
                    "St. Augustine, The City of God (Book XI)",
                    "Herman Bavinck, Reformed Dogmatics: God and Creation"
                ),
                relationships = listOf(
                    AtlasRelationship("node-yahweh", RelationType.RELATED_TO, "Yahweh is God's revealed personal covenant name."),
                    AtlasRelationship("node-trinity", RelationType.DEVELOPS_FROM, "Historic Christian dogma articulating God as Father, Son, and Holy Spirit."),
                    AtlasRelationship("node-consciousness", RelationType.CONTRASTS_WITH, "God is the eternal Creator of consciousness, not identical with human consciousness.")
                ),
                coreClaimToInvestigate = "God is an impersonal cosmic energy field identical with human consciousness.",
                xPos = 0.5f,
                yPos = 0.12f
            ),

            // 2. YAHWEH
            AtlasNode(
                id = "node-yahweh",
                name = "Yahweh",
                category = "Theology Proper",
                summary = "The sacred personal covenant name of the God of Israel (YHWH), revealed as 'I AM WHO I AM' (Exodus 3:14).",
                keyTerms = listOf("Tetragrammaton (YHWH)", "Hesed (Covenant Love)", "Holy One of Israel", "Exodus Redeemer"),
                originBackground = "Revealed specifically to Moses at the burning bush as the covenant deliverer of enslaved Israel.",
                howUsedToday = "Frequently misunderstood in pop-atheism as a localized, vindictive ancient war deity.",
                christianTheologicalMeaning = "The covenant-keeping God whom Jesus reveals and worships as Father ('Before Abraham was, I am').",
                similarities = listOf(
                    "Identified as the supreme cosmic Creator in biblical literature"
                ),
                differences = listOf(
                    "Binds Himself in ethical covenants with human historical events, unlike mythic seasonal deities"
                ),
                historicalEvidenceSummary = "Documented in ancient extra-biblical archaeology including the Mesha Stele (c. 840 BC) and Ketef Hinnom silver scrolls (c. 600 BC).",
                contestedQuestions = listOf(
                    "Pronunciation replacement with 'Adonai' / 'Lord' out of sacred reverence",
                    "How the Old Covenant redemptive pedagogy connects with the New Covenant in Christ"
                ),
                sources = listOf(
                    "Exodus 3:13-15; 34:6-7; Psalm 103",
                    "Richard Bauckham, Jesus and the God of Israel (2008)",
                    "Ketef Hinnom Amulets (Iron Age II inscriptions)"
                ),
                relationships = listOf(
                    AtlasRelationship("node-god", RelationType.RELATED_TO, "Revealed personal covenant identity of the one God."),
                    AtlasRelationship("node-jesus", RelationType.INTERPRETED_AS, "Jesus applies the sacred divine name 'I AM' (ego eimi) to Himself (John 8:58).")
                ),
                coreClaimToInvestigate = "Yahweh in the Old Testament is a harsh, separate deity from the loving Father of Jesus.",
                xPos = 0.28f,
                yPos = 0.22f
            ),

            // 3. JESUS OF NAZARETH
            AtlasNode(
                id = "node-jesus",
                name = "Jesus of Nazareth",
                category = "Christology",
                summary = "The historical 1st-century Jewish teacher, prophet, and crucified Messiah whom Christians confess rose bodily from the dead.",
                keyTerms = listOf("Yeshua", "Son of Man", "Son of God", "Messiah", "Atonement", "Resurrection"),
                originBackground = "Born in Roman Judea, active in Galilee and Jerusalem during the reign of Tiberius Caesar under Governor Pontius Pilate.",
                howUsedToday = "Universally admired across cultures, but frequently reconstructed as a political revolutionary, moral guru, or esoteric mystic.",
                christianTheologicalMeaning = "The eternal Son of God made flesh (Incarnation), the singular mediator between God and humanity.",
                similarities = listOf(
                    "Emphasized sacrificial love, humility, prayer, and care for the marginalized"
                ),
                differences = listOf(
                    "Claimed unique divine authority to forgive sins, reinterpret Torah, and judge humanity at the end of time"
                ),
                historicalEvidenceSummary = "Documented in 27 canonical New Testament texts and early non-Christian Roman/Jewish historians (Tacitus, Josephus, Pliny the Younger, Suetonius).",
                contestedQuestions = listOf(
                    "Historicity of the bodily resurrection and empty tomb",
                    "Authenticity and self-understanding of Jesus' messianic and divine claims"
                ),
                sources = listOf(
                    "Mark 1-16; Matthew 1-28; Luke 1-24; John 1-21",
                    "Cornelius Tacitus, Annals (Book XV.44, c. 116 AD)",
                    "N.T. Wright, The Resurrection of the Son of God (2003)"
                ),
                relationships = listOf(
                    AtlasRelationship("node-christ", RelationType.RELATED_TO, "Jesus is the Christ (Messiah)."),
                    AtlasRelationship("node-incarnation", RelationType.DEVELOPS_FROM, "Historic doctrine describing Jesus' two natures in one person."),
                    AtlasRelationship("node-christ-consciousness", RelationType.CONTRASTS_WITH, "Historic Christianity anchors Christ in the historical person of Jesus, not a universal state of mind.")
                ),
                coreClaimToInvestigate = "Jesus was merely an enlightened mystic who discovered the divine within himself.",
                xPos = 0.5f,
                yPos = 0.35f
            ),

            // 4. CHRIST (MESSIAH / LOGOS)
            AtlasNode(
                id = "node-christ",
                name = "Christ (Messiah / Logos)",
                category = "Christology",
                summary = "From Greek 'Christos' (anointed one), translating Hebrew 'Mashiach'. The promised Davidic King, High Priest, and divine Savior.",
                keyTerms = listOf("Mashiach", "Christos", "Logos (Word)", "Anointing", "Davidic Covenant"),
                originBackground = "Rooted in Old Testament prophetic promises (2 Samuel 7, Psalm 2, Isaiah 9 & 53, Daniel 7) of an anointed deliverer.",
                howUsedToday = "In esoteric spirituality, separated from Jesus and used as a title for an enlightened psychological or cosmic awareness.",
                christianTheologicalMeaning = "An exclusive title and office belonging to Jesus of Nazareth as the cosmic King, Redeemer, and Lord of creation.",
                similarities = listOf(
                    "Represents ultimate divine purpose and cosmic reconciliation"
                ),
                differences = listOf(
                    "In Christianity, 'Christ' is a specific historical divine Person, not a generic universal energy available to anyone"
                ),
                historicalEvidenceSummary = "Earliest Christian creed recorded by Paul: 'Christ died for our sins according to the Scriptures' (1 Cor 15:3, dated to within 3–5 years of the Crucifixion).",
                contestedQuestions = listOf(
                    "Jewish vs Christian interpretations of Old Testament messianic prophecies"
                ),
                sources = listOf(
                    "Isaiah 53; Daniel 7:13-14; 1 Corinthians 15:3-8",
                    "Craig A. Evans, Ancient Texts for New Testament Studies",
                    "Oscar Cullmann, The Christology of the New Testament"
                ),
                relationships = listOf(
                    AtlasRelationship("node-jesus", RelationType.RELATED_TO, "Christ is the office and title of Jesus of Nazareth."),
                    AtlasRelationship("node-christ-consciousness", RelationType.CONTRASTS_WITH, "Biblical Christology stands in sharp contrast to the New Age concept of 'Christ Consciousness'.")
                ),
                coreClaimToInvestigate = "'Christ' is a cosmic consciousness that Jesus tapped into, which anyone can also attain.",
                xPos = 0.72f,
                yPos = 0.35f
            ),

            // 5. TRINITY
            AtlasNode(
                id = "node-trinity",
                name = "Trinity",
                category = "Theology Proper",
                summary = "The Christian doctrine that there is one God who eternally exists as three distinct co-equal, co-eternal persons: Father, Son, and Holy Spirit.",
                keyTerms = listOf("Homoousios (same substance)", "Hypostasis (person)", "Perichoresis (mutual indwelling)", "Monotheism"),
                originBackground = "Rooted in apostolic revelation (Matthew 28:19, 2 Cor 13:14) and systematically articulated at Nicea (325 AD) and Constantinople (381 AD) against Arianism.",
                howUsedToday = "Often dismissed in pop culture as pagan corruption or confused with three separate gods (tritheism) or one god in three temporary masks (modalism).",
                christianTheologicalMeaning = "God is in His eternal essence an communion of self-giving love, grounding both unity and diversity in creation.",
                similarities = listOf(
                    "Uncompromisingly monotheistic: affirms only one divine Being"
                ),
                differences = listOf(
                    "Distinct from unitarian monotheism (Islam's Tawhid) and Hindu polytheistic trimurti (three distinct deities/emanations)"
                ),
                historicalEvidenceSummary = "Trinitarian baptismal confessions and doxologies are attested across the 1st and 2nd centuries (Didache, Ignatius, Justin Martyr, Irenaeus).",
                contestedQuestions = listOf(
                    "Filioque clause dispute between Western Latin and Eastern Orthodox traditions",
                    "Social vs Latin Trinitarian models in contemporary theology"
                ),
                sources = listOf(
                    "Matthew 28:19; John 1:1-18; 2 Corinthians 13:14",
                    "Nicene-Constantinopolitan Creed (381 AD)",
                    "Fred Sanders, The Deep Things of God: How the Trinity Changes Everything"
                ),
                relationships = listOf(
                    AtlasRelationship("node-god", RelationType.DEVELOPS_FROM, "Defines the inner relational life of the one God."),
                    AtlasRelationship("node-jesus", RelationType.RELATED_TO, "The Son is the second Person of the Trinity.")
                ),
                traceSteps = listOf(
                    TraceStep(
                        stage = 1,
                        title = "Apostolic New Testament Witnesses",
                        era = "30–95 AD",
                        description = "Apostolic writings present the Father as God, Jesus as divine Lord (Kyrios), and the Holy Spirit as personal, within strict Jewish monotheism.",
                        isDocumentedHistoricalLink = true,
                        evidenceVsInference = "Evidence: Textual citations in Paul and the Gospels (Rom 9:5, Phil 2:6, Matt 28:19)."
                    ),
                    TraceStep(
                        stage = 2,
                        title = "Early Patristic Formulations",
                        era = "100–300 AD",
                        description = "Tertullian coins the Latin terms 'Trinitas' and 'tres personae, una substantia' to defend the faith against modalism and Gnostic emanations.",
                        isDocumentedHistoricalLink = true,
                        evidenceVsInference = "Evidence: Tertullian's Against Praxeas (c. 213 AD)."
                    ),
                    TraceStep(
                        stage = 3,
                        title = "The Council of Nicaea",
                        era = "325 AD",
                        description = "Ecumenical council confirms the Son is 'homoousios' (of the same substance) with the Father against Arius's created-being thesis.",
                        isDocumentedHistoricalLink = true,
                        evidenceVsInference = "Evidence: Official conciliar canons and creed of Nicaea."
                    )
                ),
                coreClaimToInvestigate = "The Trinity was invented by the Roman Emperor Constantine at Nicaea in 325 AD.",
                xPos = 0.35f,
                yPos = 0.48f
            ),

            // 6. INCARNATION
            AtlasNode(
                id = "node-incarnation",
                name = "Incarnation",
                category = "Christology",
                summary = "The central Christian confession that the eternal Son of God took on a full human nature while remaining fully God ('The Word became flesh', John 1:14).",
                keyTerms = listOf("Enfleshment", "Hypostatic Union", "Kenosis", "Theotokos", "Chalcedon"),
                originBackground = "Proclaimed in John 1:14, Philippians 2:5-11, and formally articulated at the Council of Chalcedon (451 AD).",
                howUsedToday = "Sometimes reduced in pop-theology to a metaphor for God being 'present inside all humans'.",
                christianTheologicalMeaning = "The unique, unrepeatable historical entry of the Creator into human history to redeem fallen humanity from within.",
                similarities = listOf(
                    "Affirms the goodness and dignity of physical human existence"
                ),
                differences = listOf(
                    "Not a temporary avatar or spiritual costume; a permanent, bodily union of true God and true human"
                ),
                historicalEvidenceSummary = "Unanimously affirmed by 1st-century apostolic witnesses against early Docetism (1 John 4:2-3).",
                contestedQuestions = listOf(
                    "Understanding Christ's self-emptying (kenosis) during His earthly ministry"
                ),
                sources = listOf(
                    "John 1:1-14; Colossians 2:9; Hebrews 2:14-17",
                    "Definition of Chalcedon (451 AD)",
                    "Athanasius, On the Incarnation (De Incarnatione Verbi Dei)"
                ),
                relationships = listOf(
                    AtlasRelationship("node-jesus", RelationType.RELATED_TO, "Jesus is the Incarnate Word."),
                    AtlasRelationship("node-gnosticism", RelationType.CONTRASTS_WITH, "Incarnation celebrates the physical body; Gnosticism viewed physical flesh as inherently evil.")
                ),
                coreClaimToInvestigate = "The Incarnation is an allegory for the divine spark residing within every human soul.",
                xPos = 0.5f,
                yPos = 0.52f
            ),

            // 7. SALVATION
            AtlasNode(
                id = "node-salvation",
                name = "Salvation",
                category = "Soteriology",
                summary = "Deliverance from the guilt, power, and presence of sin into eternal reconciled communion with God through Jesus Christ.",
                keyTerms = listOf("Grace (Charis)", "Justification", "Regeneration", "Atonement", "Resurrection"),
                originBackground = "Exodus from Egyptian bondage was the Old Testament historical paradigm; Christ's Cross and Resurrection is the definitive reality.",
                howUsedToday = "Popularly equated with self-help, therapeutic well-being, social progress, or esoteric awakening.",
                christianTheologicalMeaning = "A gift of free grace received by faith in Christ's atoning sacrifice, resulting in personal transformation and future bodily resurrection.",
                similarities = listOf(
                    "Addresses the universal human experience of alienation, guilt, and mortality"
                ),
                differences = listOf(
                    "Initiated by God's grace (monergism of redemption), not earned through human asceticism, moral works, or secret gnosis"
                ),
                historicalEvidenceSummary = "Central heartbeat of New Testament preaching and apostolic letters (Romans 3-8, Ephesians 2).",
                contestedQuestions = listOf(
                    "Arminian vs Reformed understandings of divine election and human agency",
                    "The scope of cosmic redemption and the final state"
                ),
                sources = listOf(
                    "Romans 3:21-26; Ephesians 2:8-10; Titus 3:4-7",
                    "Martin Luther, Commentary on Galatians",
                    "John Stott, The Cross of Christ"
                ),
                relationships = listOf(
                    AtlasRelationship("node-gnosticism", RelationType.CONTRASTS_WITH, "Christian salvation is redemption of body and soul by grace; Gnostic salvation was escaping the physical body through secret knowledge."),
                    AtlasRelationship("node-christ-consciousness", RelationType.CONTRASTS_WITH, "Biblical salvation requires repentance and faith in Christ; Christ Consciousness claims salvation is self-awakening.")
                ),
                coreClaimToInvestigate = "Salvation simply means awakening to the divine nature already present in everyone.",
                xPos = 0.65f,
                yPos = 0.55f
            ),

            // 8. CONSCIOUSNESS
            AtlasNode(
                id = "node-consciousness",
                name = "Consciousness",
                category = "Philosophy of Mind",
                summary = "The state of being aware of one's own existence, sensations, thoughts, and surroundings (first-person subjective experience).",
                keyTerms = listOf("Subjective Experience", "Qualia", "Soul (Nephesh/Psyche)", "Imago Dei", "Hard Problem"),
                originBackground = "Investigated by ancient Hebrew and Greek thinkers (Ecclesiastes, Plato, Aristotle, Augustine) and modern neuroscience.",
                howUsedToday = "Elevated in modern pop-spirituality and quantum mysticism to ultimate reality itself ('Consciousness is God').",
                christianTheologicalMeaning = "A created faculty of the human soul reflecting the personal nature of our Creator, not itself divine.",
                similarities = listOf(
                    "Affirms that subjective human life cannot be reduced to mindless mechanistic materialism"
                ),
                differences = listOf(
                    "In Christian theism, human consciousness is finite, created, and fallible—distinct from the uncreated Creator's infinite mind"
                ),
                historicalEvidenceSummary = "Genesis 2:7: 'God breathed into his nostrils the breath of life, and the man became a living soul.'",
                contestedQuestions = listOf(
                    "The Hard Problem of Consciousness in modern analytic philosophy",
                    "Substance dualism vs non-reductive physicalism in Christian anthropology"
                ),
                sources = listOf(
                    "Genesis 2:7; Psalm 139:13-16; 1 Thessalonians 5:23",
                    "David Chalmers, The Conscious Mind (1996)",
                    "J.P. Moreland, The Soul: How We Know It's Real and Why It Matters"
                ),
                relationships = listOf(
                    AtlasRelationship("node-god", RelationType.CONTRASTS_WITH, "Consciousness is a created attribute, whereas God is the uncreated Creator."),
                    AtlasRelationship("node-christ-consciousness", RelationType.CONCEPTUALLY_RESEMBLES, "Modern Christ Consciousness conflates human consciousness with divine identity.")
                ),
                coreClaimToInvestigate = "Consciousness is the uncreated ground of all reality, making every conscious being God.",
                xPos = 0.35f,
                yPos = 0.7f
            ),

            // 9. CHRIST CONSCIOUSNESS
            AtlasNode(
                id = "node-christ-consciousness",
                name = "Christ Consciousness",
                category = "Esoteric Spirituality",
                summary = "A modern syncretic concept teaching that 'Christ' is not a historical divine Savior, but a universal higher state of spiritual awareness available to all people.",
                keyTerms = listOf("Universal Christ", "Divine Spark", "Higher Self", "Self-realization", "Syncretism"),
                originBackground = "Evolved in the late 19th and early 20th centuries through New Thought, Theosophy (Madame Blavatsky), and later 20th-century New Age movements.",
                howUsedToday = "Prevalent in alternative wellness media, mindfulness literature, and syncretic progressive theology.",
                christianTheologicalMeaning = "Alien to biblical Christianity; separates the title 'Christ' from Jesus of Nazareth, replaces the Cross with self-awakening, and promotes self-deification.",
                similarities = listOf(
                    "Borrows familiar Christian vocabulary ('Christ', 'love', 'light', 'transformation')"
                ),
                differences = listOf(
                    "Denies Jesus as the unique Son of God; denies the objective guilt of sin and the necessity of atoning sacrifice; claims humans are inherently divine"
                ),
                historicalEvidenceSummary = "Zero textual presence in 1st-century New Testament manuscripts, apostolic fathers, or historic ecumenical creeds.",
                contestedQuestions = listOf(
                    "Why do modern authors employ historic Christian terminology to teach Eastern monistic metaphysics?"
                ),
                sources = listOf(
                    "Helena Blavatsky, The Secret Doctrine (1888)",
                    "Levi H. Dowling, The Aquarian Gospel of Jesus the Christ (1908)",
                    "Douglas Groothuis, Deceived by the Light & Unmasking the New Age"
                ),
                relationships = listOf(
                    AtlasRelationship("node-christ", RelationType.CONTRASTS_WITH, "Represents a radical redefinition of Christ from a historical Savior to a psychological mental state."),
                    AtlasRelationship("node-new-age", RelationType.HISTORICALLY_INFLUENCED, "Directly influenced by and developed within 19th-century Theosophy and 20th-century New Age movements."),
                    AtlasRelationship("node-gnosticism", RelationType.CONCEPTUALLY_RESEMBLES, "Shares the Gnostic premise that salvation is secret self-awakening rather than faith in Christ."),
                    AtlasRelationship("node-christian-mysticism", RelationType.DISPUTED_CONNECTION, "Often falsely claimed to be the 'true esoteric meaning' of historic Christian mystics.")
                ),
                traceSteps = listOf(
                    TraceStep(
                        stage = 1,
                        title = "Ancient Gnosticism (2nd–3rd Century AD)",
                        era = "Early Church Era",
                        description = "Gnostic texts (e.g. Gospel of Thomas, Valentinian theology) taught that humans possess an uncreated divine spark trapped in an evil material cosmos, needing gnosis to awaken.",
                        isDocumentedHistoricalLink = false,
                        evidenceVsInference = "INFERENCE / CONCEPTUAL RESEMBLANCE: Shares the premise of salvation-as-self-discovery, but there is NO unbroken historical transmission line connecting ancient Gnostic sects to 19th-century America.",
                        historicalCaveat = "Proximity is not proof. Conceptual similarity does not prove historical derivation."
                    ),
                    TraceStep(
                        stage = 2,
                        title = "19th Century Transcendentalism & New Thought",
                        era = "1830s–1880s",
                        description = "Ralph Waldo Emerson, Phineas Quimby, and Mary Baker Eddy promoted the 'divinity of man' and suggested that Jesus was simply the first human to realize his innate divine nature.",
                        isDocumentedHistoricalLink = true,
                        evidenceVsInference = "EVIDENCE / DOCUMENTED LINK: Documented in Quimby's manuscripts and early Christian Science / New Thought publications asserting mental divinity."
                    ),
                    TraceStep(
                        stage = 3,
                        title = "Theosophical Society (Blavatsky & Besant)",
                        era = "1875–1910s",
                        description = "Helena Blavatsky and Annie Besant systematically bifurcated 'Jesus' the human prophet from 'Christ' the universal cosmic energy, publishing explicit definitions of 'Christ-consciousness'.",
                        isDocumentedHistoricalLink = true,
                        evidenceVsInference = "EVIDENCE / DOCUMENTED LINK: Primary source citations in Lucifer magazine (1887) and Besant's Esoteric Christianity (1902)."
                    ),
                    TraceStep(
                        stage = 4,
                        title = "Modern New Age & Pop-Spiritual Bestsellers",
                        era = "1970s–Present",
                        description = "Mainstreamed into contemporary culture by New Age writers, wellness teachers, and syncretic authors as 'Christ Consciousness' or the 'Universal Christ'.",
                        isDocumentedHistoricalLink = true,
                        evidenceVsInference = "EVIDENCE / DOCUMENTED LINK: Directly cited in modern popular spirituality texts."
                    )
                ),
                coreClaimToInvestigate = "The Bible teaches that everyone has a divine nature and salvation means awakening to Christ Consciousness.",
                xPos = 0.5f,
                yPos = 0.7f
            ),

            // 10. GNOSTICISM
            AtlasNode(
                id = "node-gnosticism",
                name = "Gnosticism",
                category = "Historical Tradition",
                summary = "A collection of 2nd-century syncretic religious movements emphasizing secret esoteric knowledge (gnosis) as the means to escape the material world.",
                keyTerms = listOf("Gnosis", "Demiurge", "Pleroma", "Archons", "Dualism", "Docetism"),
                originBackground = "Emerged in the eastern Roman Empire, blending Middle Platonism, Jewish apocalyptic imagery, and Christian vocabulary.",
                howUsedToday = "Romanticized in pop-culture fiction (The Da Vinci Code) and contemporary spirituality as 'the original, suppressed spirituality of Jesus'.",
                christianTheologicalMeaning = "Recognized by early church fathers (Irenaeus, Tertullian) as antithetical to apostolic Christianity because it rejected creation's goodness and Christ's genuine physical incarnation.",
                similarities = listOf(
                    "Employed biblical character names and philosophical vocabulary"
                ),
                differences = listOf(
                    "Believed the material cosmos was created by an inferior or evil deity (Demiurge); rejected physical bodily resurrection; viewed the physical body as a prison"
                ),
                historicalEvidenceSummary = "Documented extensively in the 13 Coptic papyrus codices discovered in Nag Hammadi, Egypt in 1945.",
                contestedQuestions = listOf(
                    "The degree of theological diversity among Sethian, Valentinian, and Basilidian sects"
                ),
                sources = listOf(
                    "Nag Hammadi Codices (Gospel of Thomas, Gospel of Philip)",
                    "Irenaeus of Lyons, Against Heresies (Adversus Haereses, c. 180 AD)",
                    "Alastair Logan, Gnostic Truth and Christian Heresy"
                ),
                relationships = listOf(
                    AtlasRelationship("node-christ-consciousness", RelationType.CONCEPTUALLY_RESEMBLES, "Modern Christ Consciousness shares the core idea of salvation-as-awakening, but modern history is distinct."),
                    AtlasRelationship("node-incarnation", RelationType.REACTS_AGAINST, "Gnostic Docetism denied that the divine Son truly came in physical human flesh.")
                ),
                traceSteps = listOf(
                    TraceStep(
                        stage = 1,
                        title = "Origins in 2nd-Century Roman World",
                        era = "c. 120–180 AD",
                        description = "Teachers like Valentinus and Basilides open schools in Rome and Alexandria, composing alternative gospels claiming secret traditions.",
                        isDocumentedHistoricalLink = true,
                        evidenceVsInference = "EVIDENCE: Extant Nag Hammadi Coptic translations and patristic refutations."
                    ),
                    TraceStep(
                        stage = 2,
                        title = "Patristic Critique & Canon Solidification",
                        era = "c. 180–397 AD",
                        description = "Irenaeus demonstrates that apostolic churches preserved public historical succession and public apostolic texts, leading to clear canon discernment.",
                        isDocumentedHistoricalLink = true,
                        evidenceVsInference = "EVIDENCE: Muratorian Fragment (c. 170 AD) and Festal Letter of Athanasius (367 AD)."
                    )
                ),
                coreClaimToInvestigate = "Gnosticism was the original form of Christianity before it was suppressed by church leaders.",
                xPos = 0.2f,
                yPos = 0.78f
            ),

            // 11. NEW AGE SPIRITUALITY
            AtlasNode(
                id = "node-new-age",
                name = "New Age Spirituality",
                category = "Modern Syncretism",
                summary = "A decentralized Western spiritual movement blending Eastern pantheism, Western esotericism, astrology, quantum mysticism, and self-actualization psychology.",
                keyTerms = listOf("Pantheism / Monism", "Higher Vibration", "Law of Attraction", "Cosmic Consciousness", "Age of Aquarius"),
                originBackground = "Grew out of the 19th-century Theosophical movement and the 1960s–70s Western counterculture.",
                howUsedToday = "Dominates contemporary wellness media, manifesting coaching, and alternative spirituality.",
                christianTheologicalMeaning = "Incompatible with biblical theism; denies objective sin against a holy God, moral judgment, and the need for redemption by a crucified and risen Savior.",
                similarities = listOf(
                    "Desire for transcendence, inner peace, and personal transformation"
                ),
                differences = listOf(
                    "Monistic/pantheistic ('All is One, All is God') vs the biblical Creator-creature distinction"
                ),
                historicalEvidenceSummary = "Documented in publications from Marilyn Ferguson (The Aquarian Conspiracy, 1980) to contemporary wellness channels.",
                contestedQuestions = listOf(
                    "The extent to which New Age concepts unconsciously influence contemporary church language"
                ),
                sources = listOf(
                    "Marilyn Ferguson, The Aquarian Conspiracy (1980)",
                    "Wouter Hanegraaff, New Age Religion and Western Culture (1996)",
                    "Douglas Groothuis, Confronting the New Age"
                ),
                relationships = listOf(
                    AtlasRelationship("node-christ-consciousness", RelationType.RELATED_TO, "Primary home and propagator of Christ Consciousness."),
                    AtlasRelationship("node-god", RelationType.CONTRASTS_WITH, "Replaces the personal holy Creator with an impersonal cosmic vibration.")
                ),
                coreClaimToInvestigate = "All religions are equal expressions of the same underlying New Age cosmic energy.",
                xPos = 0.65f,
                yPos = 0.85f
            ),

            // 12. CHRISTIAN MYSTICISM
            AtlasNode(
                id = "node-christian-mysticism",
                name = "Christian Mysticism",
                category = "Historical Tradition",
                summary = "The historical Christian contemplative tradition emphasizing experiential love, deep prayer, and spiritual union with God, strictly grounded in Scripture, Christ, and the Church.",
                keyTerms = listOf("Theosis / Deification", "Contemplation (Theoria)", "Union with God", "Apophatic & Kataphatic", "Dark Night of the Soul"),
                originBackground = "Practiced by the Desert Fathers and classic figures such as Bernard of Clairvaux, Julian of Norwich, Teresa of Ávila, and John of the Cross.",
                howUsedToday = "Frequently confused with Eastern pantheism or Gnosticism, leading some Christians to mistakenly reject contemplative biblical prayer.",
                christianTheologicalMeaning = "Relational union with God in love and holy will—NOT metaphysical absorption into divine substance; strictly preserves the Creator-creature boundary.",
                similarities = listOf(
                    "Pursuit of deep, experiential intimacy with the transcendent realm"
                ),
                differences = listOf(
                    "Anchored strictly in Christ's historical atoning work, biblical repentance, and the Holy Spirit; rejects monistic self-deification"
                ),
                historicalEvidenceSummary = "Documented across 1,800 years of published devotional classics and church history.",
                contestedQuestions = listOf(
                    "Distinguishing biblical meditation on Scripture (Psalm 1:2) from unbiblical mind-emptying practices"
                ),
                sources = listOf(
                    "John of the Cross, Dark Night of the Soul",
                    "Teresa of Ávila, The Interior Castle",
                    "A.W. Tozer, The Pursuit of God"
                ),
                relationships = listOf(
                    AtlasRelationship("node-god", RelationType.RELATED_TO, "Seeks personal communion with the holy Trinitarian God."),
                    AtlasRelationship("node-christ-consciousness", RelationType.DISPUTED_CONNECTION, "Modern syncretists mistakenly equate Christian mysticism with Christ Consciousness, but their theological foundations are fundamentally opposed.")
                ),
                traceSteps = listOf(
                    TraceStep(
                        stage = 1,
                        title = "Biblical Foundations of Contemplation",
                        era = "c. 50–90 AD",
                        description = "Paul speaks of communion with Christ ('it is no longer I who live, but Christ who lives in me', Gal 2:20) and John speaks of abiding in God's love (1 John 4:16).",
                        isDocumentedHistoricalLink = true,
                        evidenceVsInference = "EVIDENCE: Canonical New Testament epistles."
                    ),
                    TraceStep(
                        stage = 2,
                        title = "Desert Fathers & Classic Mystics",
                        era = "4th–16th Century",
                        description = "Monastic leaders seek intense prayer in the desert while rigorously upholding the Nicene Creed and biblical repentance.",
                        isDocumentedHistoricalLink = true,
                        evidenceVsInference = "EVIDENCE: Extensive historical manuscripts and spiritual treatises."
                    )
                ),
                coreClaimToInvestigate = "Historic Christian mystics were actually teaching Eastern pantheism in secret.",
                xPos = 0.8f,
                yPos = 0.65f
            )
        )
    )
    val nodes: StateFlow<List<AtlasNode>> = _nodes.asStateFlow()

    fun getNodeById(id: String): AtlasNode? {
        return _nodes.value.find { it.id == id }
    }

    fun toggleBookmark(id: String) {
        _nodes.update { list ->
            list.map { node ->
                if (node.id == id) {
                    node.copy(isBookmarked = !node.isBookmarked)
                } else node
            }
        }
    }

    fun searchNodes(query: String): List<AtlasNode> {
        val q = query.trim().lowercase()
        if (q.isBlank()) return _nodes.value
        return _nodes.value.filter { node ->
            node.name.lowercase().contains(q) ||
            node.category.lowercase().contains(q) ||
            node.summary.lowercase().contains(q) ||
            node.keyTerms.any { it.lowercase().contains(q) } ||
            node.howUsedToday.lowercase().contains(q)
        }
    }
}
