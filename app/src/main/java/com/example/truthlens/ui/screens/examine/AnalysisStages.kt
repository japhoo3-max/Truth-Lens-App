package com.example.truthlens.ui.screens.examine

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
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
import com.example.truthlens.data.model.ArgumentNode
import com.example.truthlens.data.model.Investigation
import com.example.truthlens.ui.components.*
import com.example.ui.theme.*

// ---------------- STAGE 7: WORLDVIEW X-RAY ----------------
@Composable
fun Stage7WorldviewXRay(viewModel: TruthLensViewModel, investigation: Investigation?) {
    if (investigation == null) return

    var selectedCategoryFilter by remember { mutableStateOf<String?>(null) }

    val categories = listOf("God", "Scripture", "Jesus", "Humanity", "Sin", "Salvation", "Knowledge", "Reality / Spirituality")

    val filteredList = if (selectedCategoryFilter == null) {
        investigation.worldviewAssumptions
    } else {
        investigation.worldviewAssumptions.filter {
            it.category.equals(selectedCategoryFilter, ignoreCase = true) ||
            it.category.contains(selectedCategoryFilter.orEmpty(), ignoreCase = true)
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LensHeader(
                categoryLabel = "STEP 7 OF 14",
                title = "SEE THE WORLDVIEW",
                subtitle = "Every claim rests on presuppositions about ultimate reality. Examine explicit and inferred assumptions across all 8 worldview categories."
            )
        }

        // Category Filter Chips
        item {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedCategoryFilter == null,
                        onClick = { selectedCategoryFilter = null },
                        label = { Text("ALL (${investigation.worldviewAssumptions.size})") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = TruthLensGold,
                            selectedLabelColor = TruthLensNavyDark
                        )
                    )
                }

                items(categories) { cat ->
                    val isSelected = selectedCategoryFilter == cat
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedCategoryFilter = if (isSelected) null else cat
                        },
                        label = { Text(cat.uppercase()) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = TruthLensSlateBlue,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }
        }

        items(filteredList) { node ->
            DiscerningCard(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                borderColor = TruthLensSlateBlue.copy(alpha = 0.45f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(TruthLensSlateBlueLight)
                        )
                        Text(
                            text = "CATEGORY: ${node.category.uppercase()}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            ),
                            color = TruthLensSlateBlueLight
                        )
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "WORLDVIEW NODE",
                            style = MaterialTheme.typography.labelSmall,
                            color = TruthLensGoldLight,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Explicit vs Inferred Assumptions
                Text(
                    text = "EXPLICIT ASSUMPTION",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensGoldLight
                )
                Text(
                    text = node.explicitAssumption,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "INFERRED PRESUPPOSITION",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSlateBlueLight
                )
                Text(
                    text = node.inferredAssumption,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "TEXTUAL / HISTORICAL EVIDENCE",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSageLight
                )
                Text(
                    text = node.evidence,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "TENSION WITH HISTORIC CHRISTIAN FAITH",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensTerracottaLight
                )
                Text(
                    text = node.tensionWithHistoricFaith,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "LINGUISTIC / CONCEPTUAL UNCERTAINTY",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = node.uncertainty,
                    style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Probing Question: ${node.probingQuestion}",
                        style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                        color = TruthLensGoldLight,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}

// ---------------- STAGE 8: ARGUMENT MAP ----------------
@Composable
fun Stage8ArgumentMap(viewModel: TruthLensViewModel, investigation: Investigation?) {
    if (investigation == null) return

    var selectedNodeForInspection by remember { mutableStateOf<ArgumentNode?>(null) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            LensHeader(
                categoryLabel = "STEP 8 OF 14",
                title = "CHECK THE BRIDGE",
                subtitle = "Check whether the premises logically support the conclusion without unsupported inferences or hidden leaps. Neutral evaluation without instant dismissal."
            )
        }

        itemsIndexed(investigation.argumentNodes) { index, node ->
            DiscerningCard(
                modifier = Modifier.clickable { selectedNodeForInspection = node },
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                borderColor = when (node.status) {
                    "Supported" -> TruthLensSage.copy(alpha = 0.5f)
                    "Unsupported Inference", "Contradicted by Text" -> TruthLensTerracotta.copy(alpha = 0.5f)
                    else -> TruthLensGold.copy(alpha = 0.5f)
                }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = node.stepType.uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensGoldLight
                    )

                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = node.status,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = when (node.status) {
                                "Supported" -> TruthLensSageLight
                                "Unsupported Inference", "Contradicted by Text" -> TruthLensTerracottaLight
                                else -> TruthLensGoldLight
                            },
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = node.text,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = node.explanation,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(
                        text = "Tap to inspect relationship details →",
                        style = MaterialTheme.typography.labelSmall,
                        color = TruthLensGoldLight
                    )
                }
            }

            if (index < investigation.argumentNodes.size - 1) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowDownward,
                        contentDescription = "Flow",
                        tint = TruthLensGold.copy(alpha = 0.6f),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }

    // Node inspection alert dialog
    if (selectedNodeForInspection != null) {
        val node = selectedNodeForInspection!!
        AlertDialog(
            onDismissRequest = { selectedNodeForInspection = null },
            title = {
                Text(
                    text = "${node.stepType}: Relationship Inspection",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "NODE STATEMENT",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensGoldLight
                    )
                    Text(text = node.text, style = MaterialTheme.typography.bodyMedium)

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "EVALUATION STATUS",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensSageLight
                    )
                    Text(text = node.status, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "LOGICAL / TEXTUAL RELATIONSHIP",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensSlateBlueLight
                    )
                    Text(text = node.explanation, style = MaterialTheme.typography.bodySmall)
                }
            },
            confirmButton = {
                Button(onClick = { selectedNodeForInspection = null }) {
                    Text("Close")
                }
            }
        )
    }
}

// ---------------- STAGE 9: REVERSE THE LENS ----------------
@Composable
fun Stage9ReverseLens(viewModel: TruthLensViewModel, investigation: Investigation?) {
    if (investigation == null) return

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LensHeader(
                categoryLabel = "STEP 9 OF 14",
                title = "REVERSE THE LENS",
                subtitle = "Assume for the moment that this claim is correct. What evidence would we expect to find? Then compare with actual historical and biblical reality."
            )
        }

        items(investigation.reverseLensItems) { item ->
            DiscerningCard(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                borderColor = when (item.matchStatus) {
                    "Mismatch" -> TruthLensTerracotta.copy(alpha = 0.5f)
                    "Match" -> TruthLensSage.copy(alpha = 0.5f)
                    else -> TruthLensGold.copy(alpha = 0.5f)
                }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "HYPOTHESIS TEST",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensGoldLight
                    )

                    Surface(
                        color = when (item.matchStatus) {
                            "Mismatch" -> TruthLensTerracottaContainer
                            "Match" -> TruthLensSageContainer
                            else -> MaterialTheme.colorScheme.surface
                        },
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = item.matchStatus.uppercase(),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = when (item.matchStatus) {
                                "Mismatch" -> TruthLensTerracottaLight
                                "Match" -> TruthLensSageLight
                                else -> TruthLensGoldLight
                            },
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = item.assumptionTested,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "EXPECTED EVIDENCE IF CLAIM WERE TRUE",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensGold
                )
                Text(
                    text = item.expectedEvidence,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "ACTUAL EVIDENCE FOUND IN TEXT & HISTORY",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSageLight
                )
                Text(
                    text = item.actualEvidence,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
