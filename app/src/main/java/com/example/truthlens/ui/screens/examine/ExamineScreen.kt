package com.example.truthlens.ui.screens.examine

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.truthlens.TruthLensViewModel
import com.example.truthlens.data.model.Investigation
import com.example.truthlens.ui.components.*
import com.example.ui.theme.*

val STAGE_TITLES = listOf(
    "Claim Capture",
    "Confirmation",
    "Peel the Claim",
    "Words Matter",
    "Scripture Lens",
    "Context Explorer",
    "Worldview X-Ray",
    "Argument Map",
    "Reverse the Lens",
    "Be Fair (Steelman)",
    "Test the Claim",
    "Current Assessment",
    "Challenge Assessment",
    "What Do You Think?"
)

val STAGE_SUBTITLES = listOf(
    "Capture what you heard without altering meaning",
    "Confirm the exact claim and isolated assertions",
    "Deconstruct into testable underlying claims",
    "Examine definitions, original languages, and shifts",
    "Categorize Scripture evidence: direct, supporting, challenging",
    "Ascend from verse to paragraph, chapter, and canon",
    "Expose presuppositions about God, Scripture, and salvation",
    "Test logical flow from premises to inferences",
    "Hypothesize expected evidence if the claim were true",
    "Understand the position in its strongest reasonable form",
    "Examine contrary passages, difficulties, and questions",
    "Multi-dimensional verdict, why, and what remains open",
    "Submit new evidence or objections to re-appraise",
    "Record your own calibrated confidence and conclusion"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExamineScreen(
    viewModel: TruthLensViewModel,
    onNavigateHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeInvestigation by viewModel.activeInvestigation.collectAsState()
    val claimInputText by viewModel.claimInputText.collectAsState()
    val inputMode by viewModel.claimInputMode.collectAsState()

    val currentStep = activeInvestigation?.currentStep ?: 1
    var showStageNavigatorSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TruthLensTopBar(
                title = activeInvestigation?.title ?: "Discernment Lens",
                subtitle = "Stage $currentStep of 14: ${STAGE_TITLES.getOrElse(currentStep - 1) { "" }}",
                canNavigateBack = true,
                onNavigateBack = {
                    if (currentStep > 1) {
                        viewModel.goToStep(currentStep - 1)
                    } else {
                        onNavigateHome()
                    }
                },
                actions = {
                    IconButton(
                        onClick = { showStageNavigatorSheet = true },
                        modifier = Modifier.testTag("open_stage_navigator_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.ViewList,
                            contentDescription = "Investigation Stages Overview",
                            tint = TruthLensGold
                        )
                    }
                },
                onProfileClick = { viewModel.toggleProfileDialog(true) }
            )
        },
        bottomBar = {
            // Stage Bottom Navigation Controls
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 6.dp,
                border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = {
                            if (currentStep > 1) {
                                viewModel.goToStep(currentStep - 1)
                            } else {
                                onNavigateHome()
                            }
                        },
                        enabled = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("step_prev_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (currentStep == 1) "HOME" else "PREVIOUS")
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.clickable { showStageNavigatorSheet = true }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.List,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp),
                                tint = TruthLensGold
                            )
                            Text(
                                text = "$currentStep / 14",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Button(
                        onClick = {
                            if (currentStep < 14) {
                                viewModel.goToStep(currentStep + 1)
                            } else {
                                onNavigateHome()
                            }
                        },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = TruthLensGold,
                            contentColor = TruthLensNavyDark
                        ),
                        modifier = Modifier
                            .height(44.dp)
                            .testTag("step_next_button")
                    ) {
                        Text(
                            text = if (currentStep == 14) "FINISH" else "NEXT STAGE",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        },
        modifier = modifier.fillMaxSize()
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Horizontal Step Stepper (Non-linear direct jump)
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                    .padding(vertical = 8.dp, horizontal = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(STAGE_TITLES) { index, title ->
                    val stepNum = index + 1
                    val isCurrent = stepNum == currentStep
                    val isPast = stepNum < currentStep

                    Surface(
                        color = when {
                            isCurrent -> TruthLensGold
                            isPast -> TruthLensNavyCard
                            else -> MaterialTheme.colorScheme.surface
                        },
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(
                            1.dp,
                            if (isCurrent) TruthLensGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                        ),
                        modifier = Modifier.clickable { viewModel.goToStep(stepNum) }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = "$stepNum",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (isCurrent) TruthLensNavyDark else MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = title,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isCurrent) TruthLensNavyDark else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Stage Content Switcher
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
            ) {
                when (currentStep) {
                    1 -> Stage1Capture(viewModel, claimInputText, inputMode)
                    2 -> Stage2Confirmation(viewModel, activeInvestigation)
                    3 -> Stage3Peel(viewModel, activeInvestigation)
                    4 -> Stage4WordsMatter(viewModel, activeInvestigation)
                    5 -> Stage5ScriptureLens(viewModel, activeInvestigation)
                    6 -> Stage6ContextExplorer(viewModel, activeInvestigation)
                    7 -> Stage7WorldviewXRay(viewModel, activeInvestigation)
                    8 -> Stage8ArgumentMap(viewModel, activeInvestigation)
                    9 -> Stage9ReverseLens(viewModel, activeInvestigation)
                    10 -> Stage10Steelman(viewModel, activeInvestigation)
                    11 -> Stage11Countercase(viewModel, activeInvestigation)
                    12 -> Stage12Assessment(viewModel, activeInvestigation)
                    13 -> Stage13Challenge(viewModel, activeInvestigation)
                    14 -> Stage14UserConclusion(viewModel, activeInvestigation, onNavigateHome)
                    else -> Stage1Capture(viewModel, claimInputText, inputMode)
                }
            }
        }
    }

    // Non-linear Stage Navigator Sheet
    if (showStageNavigatorSheet) {
        ModalBottomSheet(
            onDismissRequest = { showStageNavigatorSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "INVESTIGATION WORKSPACE",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensGold
                    )
                    IconButton(onClick = { showStageNavigatorSheet = false }) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }
                Text(
                    text = "Jump directly to any section of the investigation without losing progress.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false)
                        .heightIn(max = 480.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(STAGE_TITLES) { index, title ->
                        val stepNum = index + 1
                        val isCurrent = stepNum == currentStep
                        val isCompleted = stepNum < currentStep

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    viewModel.goToStep(stepNum)
                                    showStageNavigatorSheet = false
                                },
                            shape = RoundedCornerShape(10.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isCurrent) TruthLensNavyCard else MaterialTheme.colorScheme.surfaceVariant
                            ),
                            border = BorderStroke(
                                if (isCurrent) 1.5.dp else 1.dp,
                                if (isCurrent) TruthLensGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(
                                            when {
                                                isCurrent -> TruthLensGold
                                                isCompleted -> TruthLensSageContainer
                                                else -> MaterialTheme.colorScheme.surface
                                            }
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isCompleted && !isCurrent) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = null,
                                            tint = TruthLensSageLight,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    } else {
                                        Text(
                                            text = "$stepNum",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = if (isCurrent) TruthLensNavyDark else MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = title,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                        color = if (isCurrent) TruthLensGoldLight else MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = STAGE_SUBTITLES.getOrElse(index) { "" },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    tint = if (isCurrent) TruthLensGold else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            showStageNavigatorSheet = false
                            onNavigateHome()
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("SAVE & RESUME LATER")
                    }
                    Button(
                        onClick = { showStageNavigatorSheet = false },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = TruthLensGold,
                            contentColor = TruthLensNavyDark
                        ),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("CONTINUE", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
                    }
                }
            }
        }
    }
}
