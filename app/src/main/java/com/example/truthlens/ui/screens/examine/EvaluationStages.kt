package com.example.truthlens.ui.screens.examine

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.truthlens.TruthLensViewModel
import com.example.truthlens.data.model.Investigation
import com.example.truthlens.data.model.UserConfidenceStance
import com.example.truthlens.ui.components.*
import com.example.ui.theme.*

// ---------------- STAGE 10: BE FAIR / STEELMAN ----------------
@Composable
fun Stage10Steelman(viewModel: TruthLensViewModel, investigation: Investigation?) {
    val steelman = investigation?.steelman ?: return

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LensHeader(
                categoryLabel = "STEP 10 OF 14",
                title = "BE FAIR (STEELMAN)",
                subtitle = "Before challenging a position, understand its strongest reasonable form. Never caricature or dismiss prematurely."
            )
        }

        item {
            DiscerningCard(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                borderColor = TruthLensGold.copy(alpha = 0.45f)
            ) {
                Text(
                    text = "STRONGEST REASONABLE CASE",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensGoldLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = steelman.strongestCaseSummary,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "SUPPORTING REASONING",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSageLight
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = steelman.supportingReasoning,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            DiscerningCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                Text(
                    text = "KEY TEXTS SUPPORTERS RELY UPON",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSageLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                steelman.keyTexts.forEach { text ->
                    Text(
                        text = "• $text",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "UNDERLYING INTELLECTUAL ASSUMPTIONS",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensGoldLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                steelman.keyAssumptions.forEach { assumption ->
                    Text(
                        text = "• $assumption",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "WHAT SUPPORTERS WOULD SAY",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSlateBlueLight
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = steelman.whatSupportersWouldSay,
                    style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (steelman.unresolvedIssues.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "UNRESOLVED ISSUES IN THE STEELMAN POSITION",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensTerracottaLight
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    steelman.unresolvedIssues.forEach { issue ->
                        Text(
                            text = "• $issue",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }
            }
        }
    }
}

// ---------------- STAGE 11: TEST THE CLAIM / COUNTERCASE ----------------
@Composable
fun Stage11Countercase(viewModel: TruthLensViewModel, investigation: Investigation?) {
    val countercase = investigation?.countercase ?: return

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LensHeader(
                categoryLabel = "STEP 11 OF 14",
                title = "TEST THE CLAIM",
                subtitle = "Examine the strongest challenges, contrary biblical evidence, difficult passages, and alternative explanations."
            )
        }

        item {
            DiscerningCard(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                borderColor = TruthLensTerracotta.copy(alpha = 0.45f)
            ) {
                Text(
                    text = "STRONGEST SCRIPTURAL & LOGICAL CHALLENGE",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensTerracottaLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = countercase.strongestChallengeSummary,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        item {
            DiscerningCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                Text(
                    text = "CHALLENGING TEXTS",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensGoldLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                countercase.challengingTexts.forEach { text ->
                    Text(
                        text = "• $text",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "CONTRARY EVIDENCE",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSlateBlueLight
                )
                Spacer(modifier = Modifier.height(4.dp))
                countercase.contraryEvidence.forEach { ev ->
                    Text(
                        text = "• $ev",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "ALTERNATIVE HISTORIC INTERPRETATIONS",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSageLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                countercase.alternativeInterpretations.forEach { alt ->
                    Text(
                        text = "• $alt",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(vertical = 3.dp)
                    )
                }

                if (countercase.difficultPassages.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "DIFFICULT PASSAGES TO CONFRONT",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensTerracottaLight
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    countercase.difficultPassages.forEach { passage ->
                        Text(
                            text = "• $passage",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }

                if (countercase.unresolvedQuestions.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "UNRESOLVED QUESTIONS",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensGoldLight
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    countercase.unresolvedQuestions.forEach { q ->
                        Text(
                            text = "• $q",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }
            }
        }
    }
}

// ---------------- STAGE 12: CURRENT ASSESSMENT ----------------
@Composable
fun Stage12Assessment(viewModel: TruthLensViewModel, investigation: Investigation?) {
    val assessment = investigation?.activeAssessment ?: return

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LensHeader(
                categoryLabel = "STEP 12 OF 14",
                title = "CURRENT ASSESSMENT",
                subtitle = "Multidimensional, calibrated evaluation. Truth Lens avoids simplistic true/false answers."
            )
        }

        item {
            DiscerningCard(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                borderColor = TruthLensGold.copy(alpha = 0.5f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AssessmentPill(category = assessment.category)
                    ConfidenceBadge(confidence = assessment.confidence)
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = assessment.summary,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "CONFIDENCE CALIBRATION REASONING",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensGoldLight
                )
                Text(
                    text = assessment.confidenceExplanation,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Section: "WHY?"
        item {
            DiscerningCard(
                containerColor = Color(0xFF1E2838),
                borderColor = TruthLensGold.copy(alpha = 0.45f)
            ) {
                Text(
                    text = "WHY?",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensGoldLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = assessment.whyExplanation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Multi-dimensional metric ratings
        item {
            DiscerningCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                Text(
                    text = "DIMENSIONAL EVIDENCE BREAKDOWN",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSlateBlueLight
                )
                Spacer(modifier = Modifier.height(8.dp))

                val metrics = listOf(
                    Pair("Biblical Textual Support", assessment.biblicalTextualRating),
                    Pair("Contextual Support", assessment.contextualSupportRating),
                    Pair("Historical Evidence", assessment.historicalEvidenceRating),
                    Pair("Interpretive Disagreement", assessment.interpretiveDisagreement)
                )

                metrics.forEach { (label, value) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = value,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = TruthLensGold
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                }
            }
        }

        // Section: "WHAT REMAINS OPEN?"
        item {
            ExpandableCard(
                title = "WHAT REMAINS OPEN?",
                subtitle = "Acknowledging genuine gaps, disputes, and unresolved questions",
                initiallyExpanded = true
            ) {
                val open = assessment.whatRemainsOpen

                if (open.unresolvedQuestions.isNotEmpty()) {
                    Text(
                        text = "UNRESOLVED QUESTIONS",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensGoldLight
                    )
                    open.unresolvedQuestions.forEach { q ->
                        Text(
                            text = "• $q",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                if (open.evidenceGaps.isNotEmpty()) {
                    Text(
                        text = "EVIDENCE GAPS",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensSlateBlueLight
                    )
                    open.evidenceGaps.forEach { gap ->
                        Text(
                            text = "• $gap",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                if (open.interpretiveDisputes.isNotEmpty()) {
                    Text(
                        text = "INTERPRETIVE DISPUTES",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensTerracottaLight
                    )
                    open.interpretiveDisputes.forEach { disp ->
                        Text(
                            text = "• $disp",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                if (open.uncertainHistoricalClaims.isNotEmpty()) {
                    Text(
                        text = "UNCERTAIN HISTORICAL CLAIMS",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensSageLight
                    )
                    open.uncertainHistoricalClaims.forEach { claim ->
                        Text(
                            text = "• $claim",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                if (open.competingExplanations.isNotEmpty()) {
                    Text(
                        text = "COMPETING HISTORIC EXPLANATIONS",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensGoldLight
                    )
                    open.competingExplanations.forEach { exp ->
                        Text(
                            text = "• $exp",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }
            }
        }

        // What would change this assessment?
        item {
            DiscerningCard(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                borderColor = TruthLensSage.copy(alpha = 0.4f)
            ) {
                Text(
                    text = "WHAT WOULD CHANGE THIS ASSESSMENT?",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSageLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                assessment.whatWouldChangeAssessment.forEach { changePoint ->
                    Row(
                        modifier = Modifier.padding(vertical = 3.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ChangeCircle,
                            contentDescription = null,
                            tint = TruthLensSageLight,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = changePoint,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // AI Transparency & Provenance Report
        item {
            val report by viewModel.lastTransparencyReport.collectAsState()
            AiTransparencyCard(
                modelName = report?.model ?: "gemini-3.8-flash (Backend Proxy)",
                whyExplanation = report?.whySummary ?: assessment.whyExplanation,
                sources = (report?.sources ?: emptyList()).ifEmpty {
                    listOf("Historic Orthodoxy (Nicene-Constantinopolitan & Chalcedonian Formulations)", "Hebrew Tanakh (Masoretic / MT) & Greek New Testament (NA28)")
                },
                challengePrompt = report?.challengePrompt ?: "Test whether distinguishing ontological unity from relational persons accounts for all scriptural evidence.",
                whatRemainsOpen = (report?.whatRemainsOpen ?: emptyList()).ifEmpty {
                    assessment.whatRemainsOpen.unresolvedQuestions
                },
                isVerifiedSource = report?.isVerifiedSource ?: true
            )
        }
    }
}

// ---------------- STAGE 13: CHALLENGE THE ASSESSMENT ----------------
@Composable
fun Stage13Challenge(viewModel: TruthLensViewModel, investigation: Investigation?) {
    if (investigation == null) return

    var challengeType by remember { mutableStateOf("Passage") }
    var challengeContent by remember { mutableStateOf("") }
    var challengeRationale by remember { mutableStateOf("") }

    val types = listOf("Passage", "Argument", "Scholar / Source", "Objection", "Screenshot", "Interpretation")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LensHeader(
                categoryLabel = "STEP 13 OF 14",
                title = "CHALLENGE THE ASSESSMENT",
                subtitle = "Do you have another passage, an objection, or evidence Truth Lens missed? Submit it here to re-evaluate the assessment and view what changes."
            )
        }

        item {
            Text(
                text = "SUBMISSION TYPE",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                types.take(4).forEach { t ->
                    FilterChip(
                        selected = t == challengeType,
                        onClick = { challengeType = t },
                        label = { Text(t) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                types.drop(4).forEach { t ->
                    FilterChip(
                        selected = t == challengeType,
                        onClick = { challengeType = t },
                        label = { Text(t) }
                    )
                }
            }
        }

        item {
            OutlinedTextField(
                value = challengeContent,
                onValueChange = { challengeContent = it },
                label = { Text("Your citation, passage reference, or argument") },
                placeholder = { Text("e.g., 'What about Deuteronomy 20:16 commands regarding warfare?'") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            OutlinedTextField(
                value = challengeRationale,
                onValueChange = { challengeRationale = it },
                label = { Text("Why do you believe this affects the assessment?") },
                placeholder = { Text("Explain how this evidence challenges or refines the conclusion...") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            Button(
                onClick = {
                    viewModel.challengeCurrentAssessment(challengeType, challengeContent, challengeRationale)
                    challengeContent = ""
                    challengeRationale = ""
                },
                enabled = challengeContent.isNotBlank(),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TruthLensGold,
                    contentColor = TruthLensNavyDark
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("submit_challenge_button")
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("SUBMIT CHALLENGE & RE-APPRAISE", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
            }
        }

        if (investigation.challenges.isNotEmpty()) {
            item {
                Text(
                    text = "ASSESSMENT VERSION HISTORY",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            items(investigation.challenges) { chal ->
                DiscerningCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Challenge: ${chal.userSubmissionType}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = TruthLensGoldLight
                        )
                        Text(
                            text = "v${chal.previousVersion} → v${chal.newVersion}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = TruthLensSageLight
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "\"${chal.content}\"",
                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "WHAT CHANGED: ${chal.whatChangedSummary}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

// ---------------- STAGE 14: WHAT DO YOU THINK? ----------------
@Composable
fun Stage14UserConclusion(
    viewModel: TruthLensViewModel,
    investigation: Investigation?,
    onNavigateHome: () -> Unit
) {
    if (investigation == null) return

    var conclusionText by remember { mutableStateOf(investigation.userConclusion.conclusionText) }
    var reasonsText by remember { mutableStateOf(investigation.userConclusion.reasons) }
    var selectedStance by remember { mutableStateOf(investigation.userConclusion.confidenceStance) }
    var isSaved by remember { mutableStateOf(investigation.userConclusion.isSaved) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LensHeader(
                categoryLabel = "STEP 14 OF 14",
                title = "WHAT DO YOU THINK?",
                subtitle = "Truth Lens uses AI to teach you how to become less dependent on AI for discernment. Record your own informed conclusion."
            )
        }

        item {
            Text(
                text = "CALIBRATE YOUR CONFIDENCE STANCE",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = TruthLensGoldLight
            )
            Spacer(modifier = Modifier.height(6.dp))

            UserConfidenceStance.values().forEach { stance ->
                val isSelected = stance == selectedStance
                Surface(
                    color = if (isSelected) TruthLensNavyCard else MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(
                        if (isSelected) 2.dp else 1.dp,
                        if (isSelected) TruthLensGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                        .clickable { selectedStance = stance }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        RadioButton(
                            selected = isSelected,
                            onClick = { selectedStance = stance },
                            colors = RadioButtonDefaults.colors(selectedColor = TruthLensGold)
                        )
                        Column {
                            Text(
                                text = stance.title,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (isSelected) TruthLensGoldLight else MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = stance.nuance,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        item {
            OutlinedTextField(
                value = conclusionText,
                onValueChange = {
                    conclusionText = it
                    isSaved = false
                },
                label = { Text("Your Present Conclusion") },
                placeholder = { Text("State your informed judgment on this claim...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 100.dp)
            )
        }

        item {
            OutlinedTextField(
                value = reasonsText,
                onValueChange = {
                    reasonsText = it
                    isSaved = false
                },
                label = { Text("Your Reasons & Biblical Anchors") },
                placeholder = { Text("What passages, context, or arguments most influenced your conclusion?") },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 90.dp)
            )
        }

        item {
            Button(
                onClick = {
                    viewModel.saveUserConclusion(conclusionText, reasonsText, selectedStance)
                    isSaved = true
                },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TruthLensGold,
                    contentColor = TruthLensNavyDark
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("save_investigation_button")
            ) {
                Icon(
                    imageVector = if (isSaved) Icons.Default.Check else Icons.Default.Save,
                    contentDescription = null
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isSaved) "SAVED TO MY INVESTIGATIONS" else "SAVE INVESTIGATION",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                )
            }
        }
    }
}
