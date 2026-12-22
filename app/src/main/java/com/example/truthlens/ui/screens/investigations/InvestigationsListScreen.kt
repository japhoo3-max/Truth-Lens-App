package com.example.truthlens.ui.screens.investigations

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.truthlens.TruthLensViewModel
import com.example.truthlens.ui.components.AssessmentPill
import com.example.truthlens.ui.components.ConfidenceBadge
import com.example.truthlens.ui.components.DiscerningCard
import com.example.truthlens.ui.components.TruthLensTopBar
import com.example.ui.theme.*

@Composable
fun InvestigationsListScreen(
    viewModel: TruthLensViewModel,
    onNavigateToExamine: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val allInvestigations by viewModel.allInvestigations.collectAsState()
    var filterMode by remember { mutableStateOf("All") } // All, Saved Conclusions, In Progress

    val filteredList = when (filterMode) {
        "Saved Conclusions" -> allInvestigations.filter { it.userConclusion.isSaved }
        "In Progress" -> allInvestigations.filter { !it.userConclusion.isSaved }
        else -> allInvestigations
    }

    Scaffold(
        topBar = {
            TruthLensTopBar(
                title = "My Investigations",
                subtitle = "${allInvestigations.size} saved investigations",
                canNavigateBack = true,
                onNavigateBack = onNavigateBack,
                onProfileClick = { viewModel.toggleProfileDialog(true) }
            )
        },
        modifier = modifier.fillMaxSize()
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Filter Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("All", "Saved Conclusions", "In Progress").forEach { filter ->
                        FilterChip(
                            selected = filterMode == filter,
                            onClick = { filterMode = filter },
                            label = { Text(filter) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = TruthLensGold,
                                selectedLabelColor = TruthLensNavyDark
                            )
                        )
                    }
                }
            }

            if (filteredList.isEmpty()) {
                item {
                    DiscerningCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                        Text(
                            text = "No investigations found in this category.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(onClick = onNavigateToExamine) {
                            Text("Examine a New Claim")
                        }
                    }
                }
            } else {
                items(filteredList) { inv ->
                    DiscerningCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                viewModel.openInvestigation(inv.id)
                                onNavigateToExamine()
                            },
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        borderColor = if (inv.isFlagshipDemo) TruthLensGold.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (inv.isFlagshipDemo) {
                                Surface(
                                    color = TruthLensGold.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "FLAGSHIP DEMO",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = TruthLensGoldLight,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            } else {
                                Text(
                                    text = inv.sourceMaterialType.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Text(
                                text = "Stage ${inv.currentStep} of 14",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = TruthLensGold
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = inv.title,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "\"${inv.rawInput}\"",
                            style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        inv.activeAssessment?.let { assessment ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AssessmentPill(category = assessment.category)
                                ConfidenceBadge(confidence = assessment.confidence)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }

                        if (inv.userConclusion.isSaved) {
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text(
                                        text = "YOUR RECORDED CONCLUSION (${inv.userConclusion.confidenceStance.title})",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = TruthLensGoldLight
                                    )
                                    Text(
                                        text = inv.userConclusion.conclusionText,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 2
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (!inv.isFlagshipDemo) {
                                IconButton(
                                    onClick = { viewModel.deleteInvestigation(inv.id) },
                                    modifier = Modifier.size(36.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.DeleteOutline,
                                        contentDescription = "Delete",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Button(
                                onClick = {
                                    viewModel.openInvestigation(inv.id)
                                    onNavigateToExamine()
                                },
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            ) {
                                Text("RESUME")
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(14.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
