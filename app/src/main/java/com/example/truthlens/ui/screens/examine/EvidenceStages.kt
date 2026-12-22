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
import com.example.truthlens.data.model.EvidenceClassification
import com.example.truthlens.data.model.Investigation
import com.example.truthlens.data.model.TermDefinition
import com.example.truthlens.ui.components.*
import com.example.ui.theme.*

// ---------------- STAGE 4: WORDS MATTER ----------------
@Composable
fun Stage4WordsMatter(viewModel: TruthLensViewModel, investigation: Investigation?) {
    if (investigation == null) return

    var compareMode by remember { mutableStateOf(false) }
    var selectedTermIndexA by remember { mutableStateOf(0) }
    var selectedTermIndexB by remember { mutableStateOf(if (investigation.definitions.size > 1) 1 else 0) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LensHeader(
                categoryLabel = "STEP 4 OF 14",
                title = "WORDS MATTER",
                subtitle = "A disagreement frequently begins with different meanings assigned to the same word. Compare original, contextual, and theological usages."
            )
        }

        // Toggle Comparator
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "DEFINITIONS (${investigation.definitions.size})",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                FilterChip(
                    selected = compareMode,
                    onClick = { compareMode = !compareMode },
                    label = { Text(if (compareMode) "COMPARATOR ACTIVE" else "COMPARE DEFINITIONS") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.CompareArrows,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = TruthLensGold,
                        selectedLabelColor = TruthLensNavyDark,
                        selectedLeadingIconColor = TruthLensNavyDark
                    ),
                    modifier = Modifier.testTag("toggle_comparator_chip")
                )
            }
        }

        if (compareMode && investigation.definitions.size >= 2) {
            // Interactive Comparator
            item {
                DiscerningCard(
                    containerColor = TruthLensNavyCard,
                    borderColor = TruthLensGold
                ) {
                    Text(
                        text = "INTERACTIVE DEFINITION COMPARATOR",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensGoldLight
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Observe how adopting one definition over another radically alters whether the claim holds true:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Term A Picker
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "TERM A",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = TruthLensGold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            investigation.definitions.forEachIndexed { idx, def ->
                                val isSelected = idx == selectedTermIndexA
                                Surface(
                                    color = if (isSelected) TruthLensGold.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(
                                        1.dp,
                                        if (isSelected) TruthLensGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 2.dp)
                                        .clickable { selectedTermIndexA = idx }
                                ) {
                                    Text(
                                        text = def.term.take(16),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isSelected) TruthLensGold else MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }

                        // Term B Picker
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "TERM B",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = TruthLensSageLight
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            investigation.definitions.forEachIndexed { idx, def ->
                                val isSelected = idx == selectedTermIndexB
                                Surface(
                                    color = if (isSelected) TruthLensSage.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(
                                        1.dp,
                                        if (isSelected) TruthLensSageLight else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 2.dp)
                                        .clickable { selectedTermIndexB = idx }
                                ) {
                                    Text(
                                        text = def.term.take(16),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isSelected) TruthLensSageLight else MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    val termA = investigation.definitions[selectedTermIndexA]
                    val termB = investigation.definitions[selectedTermIndexB]

                    // Side-by-side comparison result
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "HOW DEFINITION CHOICE SHIFTS THE OUTCOME",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = TruthLensGoldLight
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "• For ${termA.term}: ${termA.interpretationDependency}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "• For ${termB.term}: ${termB.interpretationDependency}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // Definition Cards
        items(investigation.definitions) { def ->
            DiscerningCard(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                borderColor = TruthLensGold.copy(alpha = 0.35f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = def.term,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = def.originalLanguage,
                            style = MaterialTheme.typography.labelSmall,
                            color = TruthLensGoldLight,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "POSSIBLE MEANINGS",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                def.possibleMeanings.forEach { meaning ->
                    Text(
                        text = "• $meaning",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(start = 6.dp, top = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "BIBLICAL CONTEXTUAL USAGE",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSageLight
                )
                Text(
                    text = def.contextualMeaning,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "THEOLOGICAL USAGE",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSlateBlueLight
                )
                Text(
                    text = def.theologicalUsage,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "WHAT THE CLAIM APPEARS TO MEAN",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensTerracottaLight
                )
                Text(
                    text = def.whatClaimAppearsToMean,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Interpretation Dependency & Uncertainty
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(
                            text = "INTERPRETATION DEPENDENCY",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = TruthLensGoldLight
                        )
                        Text(
                            text = def.interpretationDependency,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "LINGUISTIC / HISTORICAL UNCERTAINTY",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = def.uncertainty,
                            style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

// ---------------- STAGE 5: SCRIPTURE LENS ----------------
@Composable
fun Stage5ScriptureLens(viewModel: TruthLensViewModel, investigation: Investigation?) {
    if (investigation == null) return

    var selectedFilter by remember { mutableStateOf<EvidenceClassification?>(null) }

    val filteredList = if (selectedFilter == null) {
        investigation.scriptureEvidence
    } else {
        investigation.scriptureEvidence.filter { it.classification == selectedFilter }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LensHeader(
                categoryLabel = "STEP 5 OF 14",
                title = "SEARCH THE TEXT",
                subtitle = "Evidence is categorized by relationship to the claim: Direct, Supporting, Contextual, Challenging, or Inconclusive. Never fabricate citations."
            )
        }

        // Classification Filter Chips
        item {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedFilter == null,
                        onClick = { selectedFilter = null },
                        label = { Text("ALL (${investigation.scriptureEvidence.size})") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = TruthLensGold,
                            selectedLabelColor = TruthLensNavyDark
                        )
                    )
                }

                items(EvidenceClassification.values()) { classification ->
                    val count = investigation.scriptureEvidence.count { it.classification == classification }
                    FilterChip(
                        selected = selectedFilter == classification,
                        onClick = {
                            selectedFilter = if (selectedFilter == classification) null else classification
                        },
                        label = { Text("${classification.label.uppercase()} ($count)") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = when (classification) {
                                EvidenceClassification.DIRECT -> TruthLensGold
                                EvidenceClassification.SUPPORTING -> TruthLensSage
                                EvidenceClassification.CONTEXTUAL -> TruthLensSlateBlue
                                EvidenceClassification.CHALLENGING -> TruthLensTerracotta
                                EvidenceClassification.INCONCLUSIVE -> MaterialTheme.colorScheme.surfaceVariant
                            },
                            selectedLabelColor = if (classification == EvidenceClassification.DIRECT) TruthLensNavyDark else Color.White
                        )
                    )
                }
            }
        }

        items(filteredList) { item ->
            DiscerningCard(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                borderColor = when (item.classification) {
                    EvidenceClassification.DIRECT -> TruthLensGold.copy(alpha = 0.5f)
                    EvidenceClassification.SUPPORTING -> TruthLensSage.copy(alpha = 0.5f)
                    EvidenceClassification.CHALLENGING -> TruthLensTerracotta.copy(alpha = 0.5f)
                    else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "${item.reference} (${item.translation})",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Surface(
                            color = if (item.verificationStatus.contains("REQUIRED") || item.verificationStatus.contains("UNVERIFIED"))
                                TruthLensTerracottaContainer else TruthLensSageContainer,
                            shape = RoundedCornerShape(4.dp),
                            modifier = Modifier.padding(top = 2.dp)
                        ) {
                            Text(
                                text = item.verificationStatus,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (item.verificationStatus.contains("REQUIRED") || item.verificationStatus.contains("UNVERIFIED"))
                                    TruthLensTerracottaLight else TruthLensSageLight,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    EvidenceTag(classification = item.classification)
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Scripture Text in Parchment container
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "\"${item.text}\"",
                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(12.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "CONTEXT SUMMARY",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensGoldLight
                )
                Text(
                    text = item.contextSummary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "SUPPORT / CHALLENGE RELATIONSHIP",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSageLight
                )
                Text(
                    text = item.supportRelationship,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "RELEVANCE & INTERPRETATION",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSlateBlueLight
                )
                Text(
                    text = item.interpretationNotes,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Confidence: ${item.confidence.label}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    ConfidenceBadge(confidence = item.confidence)
                }
            }
        }
    }
}

// ---------------- STAGE 6: CONTEXT EXPLORER ----------------
@Composable
fun Stage6ContextExplorer(viewModel: TruthLensViewModel, investigation: Investigation?) {
    val context = investigation?.contextHierarchy ?: return

    val layers = listOf(
        Pair("1. VERSE", context.verse),
        Pair("2. PARAGRAPH", context.paragraph),
        Pair("3. SECTION", context.section),
        Pair("4. CHAPTER", context.chapter),
        Pair("5. BOOK", context.book),
        Pair("6. CANONICAL CONNECTIONS", context.canonicalConnections)
    )

    // Map of layer expansion states
    val expandedLayers = remember {
        mutableStateMapOf<Int, Boolean>().apply {
            layers.indices.forEach { put(it, true) }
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
                categoryLabel = "STEP 6 OF 14",
                title = "LOOK AT THE CONTEXT",
                subtitle = "Ascend the hierarchy from single verse to canonical arc. Isolating verses distorts meaning."
            )
        }

        // Expand / Collapse all controls
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "HERMENEUTICAL HIERARCHY (6 LAYERS)",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                TextButton(onClick = {
                    val allExpanded = expandedLayers.values.all { it }
                    layers.indices.forEach { expandedLayers[it] = !allExpanded }
                }) {
                    Text(
                        text = if (expandedLayers.values.all { it }) "COLLAPSE ALL" else "EXPAND ALL",
                        color = TruthLensGold
                    )
                }
            }
        }

        itemsIndexed(layers) { index, (label, content) ->
            val isExpanded = expandedLayers[index] ?: true

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expandedLayers[index] = !isExpanded },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            ),
                            color = TruthLensGold
                        )
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = null,
                            tint = TruthLensGold,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    AnimatedVisibility(visible = isExpanded) {
                        Column {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = content,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        item {
            DiscerningCard(
                containerColor = Color(0xFF1E2838),
                borderColor = TruthLensGold.copy(alpha = 0.4f)
            ) {
                Text(
                    text = "WHY THIS CONTEXT MATTERS",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensGoldLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = context.whyContextMatters,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "WHAT CHANGES WHEN CONTEXT IS INCLUDED?",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSageLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = context.whatChangesWithContext,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
