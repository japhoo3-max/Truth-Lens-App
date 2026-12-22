package com.example.truthlens.ui.screens.berean

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.truthlens.TruthLensViewModel
import com.example.truthlens.data.model.*
import com.example.truthlens.ui.components.DiscerningCard
import com.example.truthlens.ui.components.TruthLensTopBar
import com.example.ui.theme.*

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BereanLabScreen(
    viewModel: TruthLensViewModel,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val challenges by viewModel.challenges.collectAsState()
    val challengeIndex by viewModel.selectedChallengeIndex.collectAsState()
    val selectedOption by viewModel.userSelectedOption.collectAsState()
    val selectedConfidence by viewModel.selectedConfidenceChoice.collectAsState()
    val answerChecked by viewModel.challengeAnswerChecked.collectAsState()
    val calibrationFeedback by viewModel.confidenceCalibrationFeedback.collectAsState()
    val levelFilter by viewModel.selectedBereanLevelFilter.collectAsState()

    val dailyBereans by viewModel.dailyBereans.collectAsState()
    val dailyStreak by viewModel.dailyStreak.collectAsState()
    val dailyCompletedToday by viewModel.dailyCompletedToday.collectAsState()
    val selectedDailyOption by viewModel.selectedDailyOption.collectAsState()
    val dailyAnswerChecked by viewModel.dailyAnswerChecked.collectAsState()

    val skills by viewModel.skills.collectAsState()
    val milestones by viewModel.milestones.collectAsState()
    val teachBackPrompts by viewModel.teachBackPrompts.collectAsState()
    val selectedPromptIdx by viewModel.selectedTeachBackPromptIndex.collectAsState()
    val teachBackText by viewModel.teachBackText.collectAsState()
    val teachBackFeedback by viewModel.teachBackFeedback.collectAsState()
    val selfTestRecords by viewModel.selfTestRecords.collectAsState()

    var activeLabTab by remember { mutableStateOf("Challenges") } // Challenges, Daily Berean, Teach It Back, Skills, Self-Test

    // Filter challenges based on selected level
    val filteredChallenges = remember(challenges, levelFilter) {
        if (levelFilter == null) challenges else challenges.filter { it.level == levelFilter }
    }
    val currentChallenge = filteredChallenges.getOrNull(challengeIndex.coerceIn(0, (filteredChallenges.size - 1).coerceAtLeast(0)))

    // State for Self-Test Sandbox
    var selfTestClaim by remember { mutableStateOf("") }
    var selfTestStep1 by remember { mutableStateOf("") }
    var selfTestStep2 by remember { mutableStateOf("") }
    var selfTestStep3 by remember { mutableStateOf("") }
    var selfTestStep4 by remember { mutableStateOf("") }
    var selfTestStep5 by remember { mutableStateOf("") }
    var selfTestConfidence by remember { mutableStateOf(UserConfidenceChoice.I_THINK) }
    var selfTestSubmitted by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TruthLensTopBar(
                title = "Berean Lab",
                subtitle = "Acts 17:11 — Learn to discern for yourself",
                canNavigateBack = true,
                onNavigateBack = onNavigateBack,
                onProfileClick = { viewModel.toggleProfileDialog(true) }
            )
        },
        modifier = modifier.fillMaxSize().testTag("berean_lab_screen")
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Lab Header Motto Banner: "I can test this myself"
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().testTag("berean_motto_card"),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = TruthLensNavyCard),
                    border = BorderStroke(1.dp, TruthLensGold.copy(alpha = 0.5f))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(TruthLensGold.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Psychology,
                                contentDescription = null,
                                tint = TruthLensGold,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "TRUTH LENS™ BEREAN LAB",
                                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp, fontWeight = FontWeight.Bold),
                                color = TruthLensGoldLight
                            )
                            Text(
                                text = "\"I can test this myself.\"",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Independent discernment training across 5 progressive levels.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Lab Navigation Tabs
            item {
                val scrollState = rememberScrollState()
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(scrollState),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("Challenges", "Daily Berean", "Teach It Back", "Skills & Milestones", "Self-Test Sandbox").forEach { tab ->
                        FilterChip(
                            selected = activeLabTab == tab,
                            onClick = { activeLabTab = tab },
                            label = { Text(tab) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = TruthLensGold,
                                selectedLabelColor = TruthLensNavyDark
                            ),
                            modifier = Modifier.testTag("tab_${tab.lowercase().replace(" ", "_")}")
                        )
                    }
                }
            }

            // Tab 1: Challenges (Levels 1 to 5)
            if (activeLabTab == "Challenges") {
                // 5 Level Filter Selector
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "FILTER BY LEVEL:",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            FilterChip(
                                selected = levelFilter == null,
                                onClick = { viewModel.selectBereanLevelFilter(null) },
                                label = { Text("All (${challenges.size})") }
                            )
                            BereanLevel.values().forEach { lvl ->
                                FilterChip(
                                    selected = levelFilter == lvl,
                                    onClick = { viewModel.selectBereanLevelFilter(lvl) },
                                    label = { Text("L${lvl.number}: ${lvl.title}") }
                                )
                            }
                        }
                    }
                }

                if (currentChallenge != null) {
                    item {
                        DiscerningCard(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            borderColor = TruthLensSage.copy(alpha = 0.5f),
                            modifier = Modifier.testTag("challenge_active_card")
                        ) {
                            // Level and Challenge Type Header
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = TruthLensSageContainer,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "LEVEL ${currentChallenge.level.number}: ${currentChallenge.level.title.uppercase()}",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = TruthLensSageLight,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }

                                Surface(
                                    color = TruthLensNavyDark,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = currentChallenge.challengeType.displayName,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TruthLensGoldLight,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = currentChallenge.title,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            if (currentChallenge.learningObjective.isNotBlank()) {
                                Text(
                                    text = "Objective: ${currentChallenge.learningObjective}",
                                    style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                    color = TruthLensGold
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "EXAMINED MATERIAL:",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "\"${currentChallenge.scenario}\"",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = currentChallenge.question,
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // Multiple Choice Options
                            currentChallenge.options.forEachIndexed { index, option ->
                                val isSelected = selectedOption == index
                                val isCorrect = index == currentChallenge.correctIndex

                                val cardBg = when {
                                    answerChecked && isCorrect -> TruthLensSageContainer
                                    answerChecked && isSelected && !isCorrect -> TruthLensTerracottaContainer
                                    isSelected -> TruthLensNavyCard
                                    else -> MaterialTheme.colorScheme.surface
                                }

                                val borderColor = when {
                                    answerChecked && isCorrect -> TruthLensSageLight
                                    answerChecked && isSelected && !isCorrect -> TruthLensTerracottaLight
                                    isSelected -> TruthLensGold
                                    else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                                }

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clickable(enabled = !answerChecked) {
                                            viewModel.selectChallengeOption(index)
                                        }
                                        .testTag("challenge_option_$index"),
                                    shape = RoundedCornerShape(10.dp),
                                    colors = CardDefaults.cardColors(containerColor = cardBg),
                                    border = BorderStroke(1.dp, borderColor)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        RadioButton(
                                            selected = isSelected,
                                            onClick = { if (!answerChecked) viewModel.selectChallengeOption(index) },
                                            colors = RadioButtonDefaults.colors(selectedColor = TruthLensGold)
                                        )
                                        Text(
                                            text = option,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Section 5: Confidence Calibration Selector
                            Text(
                                text = "HOW CONFIDENT ARE YOU IN THIS ASSESSMENT?",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = TruthLensGoldLight
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Calibrate your certainty honestly. Uncertainty is respected, not penalized.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                UserConfidenceChoice.values().forEach { choice ->
                                    val isConfSelected = selectedConfidence == choice
                                    FilterChip(
                                        selected = isConfSelected,
                                        onClick = { if (!answerChecked) viewModel.selectConfidenceChoice(choice) },
                                        label = { Text(choice.label) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = TruthLensGoldLight,
                                            selectedLabelColor = TruthLensNavyDark
                                        ),
                                        modifier = Modifier.testTag("conf_${choice.name.lowercase()}")
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Check Answer / Next Challenge
                            if (!answerChecked) {
                                Button(
                                    onClick = { viewModel.checkChallengeAnswer() },
                                    enabled = selectedOption != null,
                                    shape = RoundedCornerShape(10.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = TruthLensGold,
                                        contentColor = TruthLensNavyDark
                                    ),
                                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("check_answer_button")
                                ) {
                                    Text("CHECK ANSWER & CALIBRATION", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
                                }
                            } else {
                                // Result Card
                                DiscerningCard(
                                    containerColor = if (selectedOption == currentChallenge.correctIndex) Color(0xFF1B3326) else Color(0xFF331E1E),
                                    borderColor = if (selectedOption == currentChallenge.correctIndex) TruthLensSageLight else TruthLensTerracottaLight
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (selectedOption == currentChallenge.correctIndex) Icons.Default.CheckCircle else Icons.Default.Info,
                                            contentDescription = null,
                                            tint = if (selectedOption == currentChallenge.correctIndex) TruthLensSageLight else TruthLensTerracottaLight
                                        )
                                        Text(
                                            text = if (selectedOption == currentChallenge.correctIndex) "WELL DISCERNED!" else "DISCERNMENT INSIGHT",
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            color = if (selectedOption == currentChallenge.correctIndex) TruthLensSageLight else TruthLensTerracottaLight
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = currentChallenge.explanation,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "Core Principle: ${currentChallenge.corePrinciple}",
                                        style = MaterialTheme.typography.labelSmall.copy(fontStyle = FontStyle.Italic),
                                        color = TruthLensGoldLight
                                    )
                                }

                                // Confidence Calibration Feedback Card
                                if (!calibrationFeedback.isNullOrBlank()) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    DiscerningCard(
                                        containerColor = TruthLensNavyDark,
                                        borderColor = TruthLensGold.copy(alpha = 0.5f)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Balance,
                                                contentDescription = null,
                                                tint = TruthLensGold
                                            )
                                            Text(
                                                text = "CONFIDENCE CALIBRATION FEEDBACK",
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = TruthLensGoldLight
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = calibrationFeedback.orEmpty(),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Button(
                                    onClick = { viewModel.nextChallenge() },
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("next_challenge_button")
                                ) {
                                    Text("NEXT CHALLENGE")
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                                }
                            }
                        }
                    }
                }
            }

            // Tab 2: Daily Berean
            if (activeLabTab == "Daily Berean") {
                val daily = dailyBereans.firstOrNull()
                if (daily != null) {
                    item {
                        DiscerningCard(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            borderColor = TruthLensGold.copy(alpha = 0.5f),
                            modifier = Modifier.testTag("daily_berean_card")
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = TruthLensGold.copy(alpha = 0.15f),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "DAILY BEREAN CHALLENGE",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = TruthLensGold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(Icons.Default.LocalFireDepartment, contentDescription = "Daily Streak", tint = Color(0xFFE67E22), modifier = Modifier.size(18.dp))
                                    Text(
                                        text = "$dailyStreak Day Streak",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = Color(0xFFE67E22)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = daily.question,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = daily.contextSnippet,
                                style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            daily.options.forEachIndexed { idx, opt ->
                                val isDailySelected = selectedDailyOption == idx
                                val isCorrect = idx == daily.correctIndex
                                val bg = when {
                                    dailyAnswerChecked && isCorrect -> TruthLensSageContainer
                                    dailyAnswerChecked && isDailySelected && !isCorrect -> TruthLensTerracottaContainer
                                    isDailySelected -> TruthLensNavyCard
                                    else -> MaterialTheme.colorScheme.surface
                                }

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clickable(enabled = !dailyAnswerChecked) {
                                            viewModel.selectDailyOption(idx)
                                        },
                                    shape = RoundedCornerShape(10.dp),
                                    colors = CardDefaults.cardColors(containerColor = bg),
                                    border = BorderStroke(1.dp, if (isDailySelected) TruthLensGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        RadioButton(
                                            selected = isDailySelected,
                                            onClick = { if (!dailyAnswerChecked) viewModel.selectDailyOption(idx) },
                                            colors = RadioButtonDefaults.colors(selectedColor = TruthLensGold)
                                        )
                                        Text(text = opt, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            if (!dailyAnswerChecked) {
                                Button(
                                    onClick = { viewModel.checkDailyAnswer() },
                                    enabled = selectedDailyOption != null,
                                    shape = RoundedCornerShape(10.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = TruthLensGold, contentColor = TruthLensNavyDark),
                                    modifier = Modifier.fillMaxWidth().height(48.dp)
                                ) {
                                    Text("CHECK DAILY ANSWER", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
                                }
                            } else {
                                DiscerningCard(
                                    containerColor = TruthLensNavyDark,
                                    borderColor = TruthLensSageLight
                                ) {
                                    Text(
                                        text = "DISCERNMENT TAKEAWAY",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = TruthLensSageLight
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(text = daily.discernmentInsight, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(text = "Rule: ${daily.coreRule}", style = MaterialTheme.typography.labelSmall.copy(fontStyle = FontStyle.Italic), color = TruthLensGoldLight)
                                }
                            }
                        }
                    }
                }
            }

            // Tab 3: Teach It Back (6-Dimension Discernment Rubric)
            if (activeLabTab == "Teach It Back") {
                item {
                    DiscerningCard(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        borderColor = TruthLensGold.copy(alpha = 0.4f),
                        modifier = Modifier.testTag("teach_back_card")
                    ) {
                        Text(
                            text = "TEACH IT BACK",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Explain the issue in your own words. Truth Lens assesses your discernment quality across 6 dimensions—not theological conformity.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "SELECT TOPIC PROMPT:",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(6.dp))

                        teachBackPrompts.forEachIndexed { pIdx, prompt ->
                            val isPSelected = selectedPromptIdx == pIdx
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 3.dp)
                                    .clickable { viewModel.selectTeachBackPrompt(pIdx) },
                                shape = RoundedCornerShape(8.dp),
                                colors = CardDefaults.cardColors(containerColor = if (isPSelected) TruthLensNavyCard else MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, if (isPSelected) TruthLensGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(text = prompt.topic, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = if (isPSelected) TruthLensGoldLight else MaterialTheme.colorScheme.onSurface)
                                    Text(text = prompt.claimToExplain, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            value = teachBackText,
                            onValueChange = { viewModel.onTeachBackTextChanged(it) },
                            label = { Text("Your explanation...") },
                            placeholder = { Text("Outline the claim, examine Scripture in context, address opposing views fairly, and distinguish facts from inferences...") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 160.dp)
                                .testTag("teach_back_input"),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = { viewModel.evaluateTeachBack() },
                            enabled = teachBackText.isNotBlank(),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = TruthLensGold,
                                contentColor = TruthLensNavyDark
                            ),
                            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("evaluate_teach_back_button")
                        ) {
                            Icon(Icons.Default.Psychology, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("EVALUATE MY EXPLANATION", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
                        }
                    }
                }

                // Teach Back 6-Dimension Feedback
                if (teachBackFeedback != null) {
                    item {
                        teachBackFeedback?.let { fb ->
                            DiscerningCard(
                                containerColor = Color(0xFF162332),
                                borderColor = TruthLensSageLight,
                                modifier = Modifier.testTag("teach_back_feedback_card")
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "DISCERNMENT QUALITY EVALUATION",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = TruthLensSageLight
                                    )
                                    Surface(
                                        color = TruthLensSageContainer,
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = "DISCERNMENT: ${fb.score}/100",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = TruthLensSageLight,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(
                                    text = "Evaluated on discernment rigor, evidence, and intellectual charity (NOT theological conformity):",
                                    style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(text = "1. Clarity: ${fb.clarityAssessment}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = "2. Evidence: ${fb.evidenceUsage}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = "3. Context: Accounts for authorial intent and canonical arc.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = "4. Fairness: ${fb.fairnessToOpposition}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = "5. Fact vs. Interpretation: ${fb.distinctionFactVsInterpretation}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = "6. Confidence: ${fb.confidenceCalibration}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)

                                Spacer(modifier = Modifier.height(12.dp))

                                Text(
                                    text = fb.encouragement,
                                    style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                    color = TruthLensGoldLight
                                )
                            }
                        }
                    }
                }
            }

            // Tab 4: Skills & Milestones (Tracking the 8 explicit discernment competencies)
            if (activeLabTab == "Skills & Milestones") {
                item {
                    Text(
                        text = "8 DISCERNMENT COMPETENCIES (NOT A CORRECTNESS SCORE)",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                items(skills) { skill ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = skill.name,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${skill.score}%",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = TruthLensGold
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = skill.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            LinearProgressIndicator(
                                progress = { skill.score / 100f },
                                modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                                color = TruthLensGold,
                                trackColor = MaterialTheme.colorScheme.surface
                            )
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "DISCERNMENT MILESTONES",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                items(milestones) { m ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = if (m.isUnlocked) TruthLensNavyCard else MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, if (m.isUnlocked) TruthLensSageLight else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(if (m.isUnlocked) TruthLensSageContainer else MaterialTheme.colorScheme.surfaceVariant),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (m.isUnlocked) Icons.Default.CheckCircle else Icons.Default.Lock,
                                    contentDescription = null,
                                    tint = if (m.isUnlocked) TruthLensSageLight else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = m.title,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = m.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = "${m.progress}/${m.target}",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (m.isUnlocked) TruthLensSageLight else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Tab 5: "I Can Test This Myself" (Self-Test Sandbox without AI)
            if (activeLabTab == "Self-Test Sandbox") {
                item {
                    DiscerningCard(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        borderColor = TruthLensGold.copy(alpha = 0.5f),
                        modifier = Modifier.testTag("self_test_sandbox_card")
                    ) {
                        Text(
                            text = "INDEPENDENT DISCERNMENT WORKBOOK",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = TruthLensGoldLight
                        )
                        Text(
                            text = "\"I can test this myself.\"",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Apply the 5 Berean levels to any claim you have encountered in sermons, books, or social media—without relying on AI.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        OutlinedTextField(
                            value = selfTestClaim,
                            onValueChange = { selfTestClaim = it },
                            label = { Text("Claim you heard (e.g. from sermon or podcast)") },
                            placeholder = { Text("e.g. 'God promised in Isaiah 53 that Christians will never get physically sick.'") },
                            modifier = Modifier.fillMaxWidth().testTag("self_test_claim_input"),
                            shape = RoundedCornerShape(10.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = selfTestStep1,
                            onValueChange = { selfTestStep1 = it },
                            label = { Text("Level 1 — NOTICE: What is actually being claimed?") },
                            placeholder = { Text("Separate the speaker's emotional delivery from the proposition...") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = selfTestStep2,
                            onValueChange = { selfTestStep2 = it },
                            label = { Text("Level 2 — TEST: What does the Scripture context reveal?") },
                            placeholder = { Text("Check surrounding verses, chapter, and canonical arc...") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = selfTestStep3,
                            onValueChange = { selfTestStep3 = it },
                            label = { Text("Level 3 — DISCERN: What unstated assumptions are present?") },
                            placeholder = { Text("Presuppositions about suffering, atonement, or covenant...") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = selfTestStep4,
                            onValueChange = { selfTestStep4 = it },
                            label = { Text("Level 4 — TEACH: How would you explain this charitably?") },
                            placeholder = { Text("Steelman the concern, explain with gentle clarity...") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = selfTestStep5,
                            onValueChange = { selfTestStep5 = it },
                            label = { Text("Level 5 — RESEARCH: What questions require deeper study?") },
                            placeholder = { Text("Hebrew/Greek words, historic commentaries, parallel passages...") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "YOUR CALIBRATED CONFIDENCE:",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = TruthLensGoldLight
                        )
                        Spacer(modifier = Modifier.height(6.dp))

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            UserConfidenceChoice.values().forEach { c ->
                                FilterChip(
                                    selected = selfTestConfidence == c,
                                    onClick = { selfTestConfidence = c },
                                    label = { Text(c.label) }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Button(
                            onClick = {
                                viewModel.submitSelfTest(
                                    rawClaim = selfTestClaim,
                                    step1 = selfTestStep1,
                                    step2 = selfTestStep2,
                                    step3 = selfTestStep3,
                                    step4 = selfTestStep4,
                                    step5 = selfTestStep5,
                                    confidence = selfTestConfidence
                                )
                                selfTestSubmitted = true
                                selfTestClaim = ""
                                selfTestStep1 = ""
                                selfTestStep2 = ""
                                selfTestStep3 = ""
                                selfTestStep4 = ""
                                selfTestStep5 = ""
                            },
                            enabled = selfTestClaim.isNotBlank(),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = TruthLensGold, contentColor = TruthLensNavyDark),
                            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("save_self_test_button")
                        ) {
                            Icon(Icons.Default.Save, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("SAVE TO MY DISCERNMENT LOG", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
                        }
                    }
                }

                if (selfTestRecords.isNotEmpty()) {
                    item {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "MY INDEPENDENT INVESTIGATIONS (${selfTestRecords.size})",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    items(selfTestRecords) { rec ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            border = BorderStroke(1.dp, TruthLensGold.copy(alpha = 0.3f))
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(text = "\"${rec.rawClaim}\"", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = "1. Notice: ${rec.step1ClaimIdentified}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(text = "2. Test: ${rec.step2EvidenceExamined}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(text = "3. Discern: ${rec.step3AssumptionsSpotted}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(text = "4. Teach: ${rec.step4TeachBackSummary}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(text = "5. Research: ${rec.step5ResearchQuestions}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(text = "Calibrated Stance: ${rec.confidence.label}", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = TruthLensGoldLight)
                            }
                        }
                    }
                }
            }
        }
    }
}
