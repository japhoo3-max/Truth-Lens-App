@file:OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
package com.example.truthlens.ui.screens.atlas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.input.pointer.pointerInput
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
fun AtlasScreen(
    viewModel: TruthLensViewModel,
    onNavigateBack: () -> Unit,
    onNavigateToExamine: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val nodes by viewModel.atlasNodes.collectAsState()
    val selectedId by viewModel.selectedAtlasNodeId.collectAsState()
    val searchQuery by viewModel.atlasSearchQuery.collectAsState()
    val categoryFilter by viewModel.selectedAtlasCategoryFilter.collectAsState()
    val showOnlyBookmarked by viewModel.showOnlyBookmarkedAtlas.collectAsState()

    var showTraceDialog by remember { mutableStateOf(false) }
    var showGraphView by remember { mutableStateOf(false) }

    // Filter nodes by query, category, and bookmarks
    val filteredNodes = remember(nodes, searchQuery, categoryFilter, showOnlyBookmarked) {
        nodes.filter { node ->
            val matchesQuery = searchQuery.isBlank() ||
                node.name.contains(searchQuery, ignoreCase = true) ||
                node.summary.contains(searchQuery, ignoreCase = true) ||
                node.keyTerms.any { it.contains(searchQuery, ignoreCase = true) }
            val matchesCat = categoryFilter == null || categoryFilter == "All" || node.category.equals(categoryFilter, ignoreCase = true)
            val matchesBookmark = !showOnlyBookmarked || node.isBookmarked
            matchesQuery && matchesCat && matchesBookmark
        }
    }

    val selectedNode = nodes.find { it.id == selectedId } ?: filteredNodes.firstOrNull() ?: nodes.firstOrNull()

    val categories = remember(nodes) {
        listOf("All") + nodes.map { it.category }.distinct()
    }

    Scaffold(
        topBar = {
            TruthLensTopBar(
                title = "Knowledge Atlas",
                subtitle = "God • Christ • Consciousness",
                canNavigateBack = true,
                onNavigateBack = onNavigateBack,
                onProfileClick = { viewModel.toggleProfileDialog(true) }
            )
        },
        modifier = modifier.fillMaxSize().testTag("knowledge_atlas_screen")
    ) { paddingValues ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            val isTablet = maxWidth >= 720.dp

            if (isTablet) {
                // Two-Pane Tablet Layout: Left Pane List/Graph, Right Pane Node Detail
                Row(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Left Pane: Map & Concept Selector
                    Card(
                        modifier = Modifier.weight(0.42f).fillMaxHeight(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            AtlasHeaderControls(
                                searchQuery = searchQuery,
                                onSearchQueryChange = { viewModel.setAtlasSearchQuery(it) },
                                showOnlyBookmarked = showOnlyBookmarked,
                                onToggleBookmarks = { viewModel.toggleShowOnlyBookmarkedAtlas() },
                                showGraphView = showGraphView,
                                onToggleGraph = { showGraphView = !showGraphView },
                                categories = categories,
                                selectedCategory = categoryFilter,
                                onSelectCategory = { viewModel.setAtlasCategoryFilter(it) }
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            if (showGraphView) {
                                InteractiveConceptGraph(
                                    nodes = nodes,
                                    selectedNodeId = selectedNode?.id,
                                    onSelectNode = { viewModel.selectAtlasNode(it) },
                                    modifier = Modifier.weight(1f).fillMaxWidth()
                                )
                            } else {
                                LazyColumn(
                                    modifier = Modifier.weight(1f).fillMaxWidth(),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    items(filteredNodes) { node ->
                                        ConceptListItem(
                                            node = node,
                                            isSelected = node.id == selectedNode?.id,
                                            onSelect = { viewModel.selectAtlasNode(node.id) },
                                            onToggleBookmark = { viewModel.toggleAtlasBookmark(node.id) }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Right Pane: Complete Concept Node View
                    Card(
                        modifier = Modifier.weight(0.58f).fillMaxHeight(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        border = BorderStroke(1.dp, TruthLensGold.copy(alpha = 0.4f))
                    ) {
                        if (selectedNode != null) {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize().padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                item {
                                    ProximityIsNotProofBanner()
                                }
                                item {
                                    ConceptDetailHeader(
                                        node = selectedNode,
                                        onTraceClick = { showTraceDialog = true },
                                        onBookmarkClick = { viewModel.toggleAtlasBookmark(selectedNode.id) },
                                        onExamineClick = {
                                            viewModel.examineAtlasIdea(selectedNode, onNavigateToExamine)
                                        }
                                    )
                                }
                                item {
                                    ConceptDetailContent(
                                        node = selectedNode,
                                        allNodes = nodes,
                                        onSelectRelatedNode = { viewModel.selectAtlasNode(it) }
                                    )
                                }
                            }
                        } else {
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                Text("Select a concept to inspect", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            } else {
                // Phone Layout: Fluid Single-Column
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Core Principle Banner: Proximity is not proof
                    item {
                        ProximityIsNotProofBanner()
                    }

                    // Region Header Badge: God • Christ • Consciousness
                    item {
                        RegionHeaderCard(
                            nodeCount = nodes.size,
                            showGraphView = showGraphView,
                            onToggleGraph = { showGraphView = !showGraphView }
                        )
                    }

                    // Search, Categories, and Bookmark filter
                    item {
                        AtlasHeaderControls(
                            searchQuery = searchQuery,
                            onSearchQueryChange = { viewModel.setAtlasSearchQuery(it) },
                            showOnlyBookmarked = showOnlyBookmarked,
                            onToggleBookmarks = { viewModel.toggleShowOnlyBookmarkedAtlas() },
                            showGraphView = showGraphView,
                            onToggleGraph = { showGraphView = !showGraphView },
                            categories = categories,
                            selectedCategory = categoryFilter,
                            onSelectCategory = { viewModel.setAtlasCategoryFilter(it) }
                        )
                    }

                    // Interactive Graph Map Preview (if toggled)
                    if (showGraphView) {
                        item {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(260.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = TruthLensNavyDark),
                                border = BorderStroke(1.dp, TruthLensGold.copy(alpha = 0.4f))
                            ) {
                                InteractiveConceptGraph(
                                    nodes = nodes,
                                    selectedNodeId = selectedNode?.id,
                                    onSelectNode = { viewModel.selectAtlasNode(it) },
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }
                    }

                    // Horizontal Concept Chips
                    item {
                        Text(
                            text = "CONCEPTS IN THIS REGION (${filteredNodes.size}):",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth().testTag("atlas_concept_chips_row")
                        ) {
                            items(filteredNodes) { node ->
                                val isSelected = node.id == selectedNode?.id
                                FilterChip(
                                    selected = isSelected,
                                    onClick = { viewModel.selectAtlasNode(node.id) },
                                    label = { Text(node.name) },
                                    leadingIcon = if (node.isBookmarked) {
                                        { Icon(Icons.Default.Bookmark, contentDescription = null, modifier = Modifier.size(14.dp), tint = TruthLensGold) }
                                    } else null,
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = TruthLensGold,
                                        selectedLabelColor = TruthLensNavyDark
                                    ),
                                    modifier = Modifier.testTag("chip_${node.id}")
                                )
                            }
                        }
                    }

                    // Selected Concept Node Detail View
                    if (selectedNode != null) {
                        item {
                            ConceptDetailHeader(
                                node = selectedNode,
                                onTraceClick = { showTraceDialog = true },
                                onBookmarkClick = { viewModel.toggleAtlasBookmark(selectedNode.id) },
                                onExamineClick = {
                                    viewModel.examineAtlasIdea(selectedNode, onNavigateToExamine)
                                }
                            )
                        }

                        item {
                            ConceptDetailContent(
                                node = selectedNode,
                                allNodes = nodes,
                                onSelectRelatedNode = { viewModel.selectAtlasNode(it) }
                            )
                        }
                    }
                }
            }
        }
    }

    // Trace The Idea Modal Dialog (CONCEPT -> RELATED -> HISTORICAL -> MODERN)
    if (showTraceDialog && selectedNode?.traceSteps?.isNotEmpty() == true) {
        TraceIdeaDialog(
            node = selectedNode,
            onDismiss = { showTraceDialog = false }
        )
    }
}

@Composable
fun ProximityIsNotProofBanner() {
    Surface(
        color = Color(0xFF1E2638),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, TruthLensGold.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth().testTag("proximity_is_not_proof_banner")
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = null,
                tint = TruthLensGold,
                modifier = Modifier.size(22.dp)
            )
            Column {
                Text(
                    text = "CORE PRINCIPLE: PROXIMITY IS NOT PROOF",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp),
                    color = TruthLensGoldLight
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "Distinguish CONCEPTUAL SIMILARITY from DOCUMENTED HISTORICAL INFLUENCE. Superficial resemblance between ideas does not prove historical copying or origin. Always demand documented genealogy.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun RegionHeaderCard(
    nodeCount: Int,
    showGraphView: Boolean,
    onToggleGraph: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = TruthLensNavyCard),
        border = BorderStroke(1.dp, TruthLensGold.copy(alpha = 0.3f))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "ACTIVE ATLAS REGION",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp, fontWeight = FontWeight.Bold),
                    color = TruthLensGoldLight
                )
                Text(
                    text = "GOD • CHRIST • CONSCIOUSNESS",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "$nodeCount core theological, christological, and philosophical concepts mapped.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(
                onClick = onToggleGraph,
                modifier = Modifier.size(48.dp).testTag("toggle_graph_button")
            ) {
                Icon(
                    imageVector = if (showGraphView) Icons.Default.List else Icons.Default.Hub,
                    contentDescription = "Toggle Map View",
                    tint = TruthLensGold
                )
            }
        }
    }
}

@Composable
fun AtlasHeaderControls(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    showOnlyBookmarked: Boolean,
    onToggleBookmarks: () -> Unit,
    showGraphView: Boolean,
    onToggleGraph: () -> Unit,
    categories: List<String>,
    selectedCategory: String?,
    onSelectCategory: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // Search Input
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            placeholder = { Text("Search concepts, key terms, or origins...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = TruthLensGold) },
            trailingIcon = if (searchQuery.isNotEmpty()) {
                { IconButton(onClick = { onSearchQueryChange("") }) { Icon(Icons.Default.Clear, contentDescription = "Clear") } }
            } else null,
            modifier = Modifier.fillMaxWidth().testTag("atlas_search_input"),
            shape = RoundedCornerShape(10.dp),
            singleLine = true
        )

        // Category Filter Row + Bookmark Toggle
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilterChip(
                selected = showOnlyBookmarked,
                onClick = onToggleBookmarks,
                label = { Text("Saved") },
                leadingIcon = { Icon(Icons.Default.Bookmark, contentDescription = null, modifier = Modifier.size(14.dp)) },
                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = TruthLensGoldLight, selectedLabelColor = TruthLensNavyDark)
            )

            categories.forEach { cat ->
                val isSelected = (selectedCategory == null && cat == "All") || selectedCategory == cat
                FilterChip(
                    selected = isSelected,
                    onClick = { onSelectCategory(cat) },
                    label = { Text(cat) },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = TruthLensGold, selectedLabelColor = TruthLensNavyDark)
                )
            }
        }
    }
}

@Composable
fun ConceptListItem(
    node: AtlasNode,
    isSelected: Boolean,
    onSelect: () -> Unit,
    onToggleBookmark: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() },
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = if (isSelected) TruthLensNavyCard else MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, if (isSelected) TruthLensGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = node.name,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = if (isSelected) TruthLensGoldLight else MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = node.category,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onToggleBookmark, modifier = Modifier.size(36.dp)) {
                Icon(
                    imageVector = if (node.isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                    contentDescription = "Bookmark",
                    tint = if (node.isBookmarked) TruthLensGold else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun ConceptDetailHeader(
    node: AtlasNode,
    onTraceClick: () -> Unit,
    onBookmarkClick: () -> Unit,
    onExamineClick: () -> Unit
) {
    DiscerningCard(
        containerColor = MaterialTheme.colorScheme.surfaceVariant,
        borderColor = TruthLensGold.copy(alpha = 0.5f),
        modifier = Modifier.testTag("concept_detail_header_card")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Surface(
                    color = TruthLensSageContainer,
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = node.category.uppercase(),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = TruthLensSageLight,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = node.name,
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            IconButton(
                onClick = onBookmarkClick,
                modifier = Modifier.size(44.dp).testTag("save_to_atlas_button")
            ) {
                Icon(
                    imageVector = if (node.isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                    contentDescription = "Save to Atlas",
                    tint = if (node.isBookmarked) TruthLensGold else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Action Buttons Row: TRACE THE IDEA + EXAMINE THIS IDEA (The Bridge!)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (node.traceSteps.isNotEmpty()) {
                OutlinedButton(
                    onClick = onTraceClick,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, TruthLensGold),
                    modifier = Modifier.weight(1f).height(44.dp).testTag("trace_idea_button")
                ) {
                    Icon(Icons.Default.Timeline, contentDescription = null, modifier = Modifier.size(16.dp), tint = TruthLensGold)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("TRACE THE IDEA", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = TruthLensGoldLight)
                }
            }

            Button(
                onClick = onExamineClick,
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TruthLensGold,
                    contentColor = TruthLensNavyDark
                ),
                modifier = Modifier.weight(1f).height(44.dp).testTag("examine_this_idea_button")
            ) {
                Icon(Icons.Default.Search, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("EXAMINE THIS IDEA", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // WHAT IS IT?
        Text(
            text = "WHAT IS IT?",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = TruthLensGoldLight
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = node.summary,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )

        // KEY TERMS
        if (node.keyTerms.isNotEmpty()) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "KEY TERMS:",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                node.keyTerms.forEach { term ->
                    Surface(
                        color = TruthLensNavyDark,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = term,
                            style = MaterialTheme.typography.labelSmall,
                            color = TruthLensGoldLight,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ConceptDetailContent(
    node: AtlasNode,
    allNodes: List<AtlasNode>,
    onSelectRelatedNode: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // HISTORICAL BACKGROUND & MODERN USAGE
        DiscerningCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
            Text(
                text = "HISTORICAL BACKGROUND",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = TruthLensSlateBlueLight
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = node.originBackground, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "HOW IS IT USED TODAY?",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = TruthLensSlateBlueLight
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = node.howUsedToday, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        // CHRISTIAN CONTEXT
        DiscerningCard(
            containerColor = Color(0xFF162332),
            borderColor = TruthLensSageLight.copy(alpha = 0.5f)
        ) {
            Text(
                text = "CHRISTIAN CONTEXT & ORTHODOX BOUNDARIES",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = TruthLensSageLight
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = node.christianTheologicalMeaning,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Historical Evidence: ${node.historicalEvidenceSummary}",
                style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // SIMILARITIES & DIFFERENCES
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DiscerningCard(
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Text(
                    text = "SIMILARITIES",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSageLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                node.similarities.forEach { sim ->
                    Text(text = "• $sim", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.padding(vertical = 2.dp))
                }
            }

            DiscerningCard(
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Text(
                    text = "DIFFERENCES",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensTerracottaLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                node.differences.forEach { diff ->
                    Text(text = "• $diff", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.padding(vertical = 2.dp))
                }
            }
        }

        // CONTESTED QUESTIONS
        if (node.contestedQuestions.isNotEmpty()) {
            DiscerningCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                Text(
                    text = "CONTESTED QUESTIONS",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensGoldLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                node.contestedQuestions.forEach { q ->
                    Text(text = "• $q", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.padding(vertical = 2.dp))
                }
            }
        }

        // SOURCES & PRIMARY TEXTS
        if (node.sources.isNotEmpty()) {
            DiscerningCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                Text(
                    text = "SOURCES & SCHOLARLY REFERENCES",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSlateBlueLight
                )
                Spacer(modifier = Modifier.height(6.dp))
                node.sources.forEach { src ->
                    Text(text = "📚 $src", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(vertical = 2.dp))
                }
            }
        }

        // RELATED CONCEPTS & RELATIONSHIPS
        if (node.relationships.isNotEmpty()) {
            DiscerningCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                Text(
                    text = "RELATED CONCEPTS & CONNECTIONS",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensSlateBlueLight
                )
                Spacer(modifier = Modifier.height(8.dp))

                node.relationships.forEach { rel ->
                    val target = allNodes.find { it.id == rel.targetNodeId }
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable { target?.let { onSelectRelatedNode(it.id) } }
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = target?.name ?: rel.targetNodeId,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = TruthLensGoldLight
                                )
                                Surface(
                                    color = if (rel.relationType.isHistorical) TruthLensSageContainer else TruthLensNavyDark,
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        text = rel.relationType.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (rel.relationType.isHistorical) TruthLensSageLight else TruthLensSlateBlueLight,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = rel.note, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InteractiveConceptGraph(
    nodes: List<AtlasNode>,
    selectedNodeId: String?,
    onSelectNode: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(TruthLensNavyDark)
            .pointerInput(nodes) {
                detectTapGestures { offset ->
                    val width = size.width
                    val height = size.height
                    nodes.forEach { node ->
                        val nodeX = node.xPos * width
                        val nodeY = node.yPos * height
                        val distance = kotlin.math.hypot(offset.x - nodeX, offset.y - nodeY)
                        if (distance <= 28f * density) {
                            onSelectNode(node.id)
                        }
                    }
                }
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val canvasW = size.width
            val canvasH = size.height

            // Draw Relationship Lines
            nodes.forEach { src ->
                val srcX = src.xPos * canvasW
                val srcY = src.yPos * canvasH

                src.relationships.forEach { rel ->
                    val dest = nodes.find { it.id == rel.targetNodeId }
                    if (dest != null) {
                        val destX = dest.xPos * canvasW
                        val destY = dest.yPos * canvasH

                        val lineColor = when (rel.relationType) {
                            RelationType.DEVELOPS_FROM, RelationType.HISTORICALLY_INFLUENCED, RelationType.HISTORICALLY_INFLUENCED_BY -> TruthLensSageLight.copy(alpha = 0.5f)
                            RelationType.CONTRASTS_WITH, RelationType.REACTS_AGAINST -> TruthLensTerracottaLight.copy(alpha = 0.5f)
                            RelationType.CONCEPTUALLY_RESEMBLES, RelationType.DISPUTED_CONNECTION -> TruthLensSlateBlueLight.copy(alpha = 0.4f)
                            else -> TruthLensGold.copy(alpha = 0.35f)
                        }

                        drawLine(
                            color = lineColor,
                            start = Offset(srcX, srcY),
                            end = Offset(destX, destY),
                            strokeWidth = 2f,
                            pathEffect = if (rel.relationType == RelationType.CONCEPTUALLY_RESEMBLES || rel.relationType == RelationType.DISPUTED_CONNECTION) {
                                PathEffect.dashPathEffect(floatArrayOf(8f, 8f), 0f)
                            } else null
                        )
                    }
                }
            }

            // Draw Nodes
            nodes.forEach { node ->
                val nodeX = node.xPos * canvasW
                val nodeY = node.yPos * canvasH
                val isSelected = node.id == selectedNodeId

                val circleColor = when (node.category) {
                    "Theology Proper" -> TruthLensGold
                    "Christology" -> TruthLensSage
                    "Soteriology" -> TruthLensSlateBlue
                    "Philosophy of Mind" -> Color(0xFF6B8E23)
                    else -> TruthLensTerracotta
                }

                // Node circle
                drawCircle(
                    color = circleColor,
                    radius = if (isSelected) 18f else 12f,
                    center = Offset(nodeX, nodeY)
                )

                if (isSelected) {
                    drawCircle(
                        color = Color.White,
                        radius = 22f,
                        center = Offset(nodeX, nodeY),
                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3f)
                    )
                }
            }
        }

        // Legend Overlay
        Surface(
            color = Color(0xCC0D1B2A),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(8.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Tap node to inspect", style = MaterialTheme.typography.labelSmall, color = TruthLensGoldLight)
            }
        }
    }
}

@Composable
fun TraceIdeaDialog(
    node: AtlasNode,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column {
                Text(
                    text = "TRACE THE IDEA: ${node.name.uppercase()}",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
                Text(
                    text = "CONCEPT → RELATED CONCEPT → HISTORICAL DEVELOPMENT → MODERN USAGE",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = TruthLensGoldLight
                )
            }
        },
        text = {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.testTag("trace_idea_steps_list")
            ) {
                item {
                    Text(
                        text = "Clearly distinguishing DOCUMENTED EVIDENCE from INFERENTIAL RESEMBLANCE:",
                        style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                items(node.traceSteps) { step ->
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(
                            1.dp,
                            if (step.isDocumentedHistoricalLink) TruthLensSage.copy(alpha = 0.5f) else TruthLensTerracotta.copy(alpha = 0.5f)
                        )
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Stage ${step.stage}: ${step.title}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = TruthLensGoldLight
                                )
                                Surface(
                                    color = if (step.isDocumentedHistoricalLink) TruthLensSageContainer else TruthLensTerracottaContainer,
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        text = if (step.isDocumentedHistoricalLink) "DOCUMENTED EVIDENCE" else "CONCEPTUAL INFERENCE",
                                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, fontWeight = FontWeight.Bold),
                                        color = if (step.isDocumentedHistoricalLink) TruthLensSageLight else TruthLensTerracottaLight,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }

                            Text(
                                text = "Era: ${step.era}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = step.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            if (step.evidenceVsInference.isNotBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = step.evidenceVsInference,
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = if (step.isDocumentedHistoricalLink) TruthLensSageLight else TruthLensTerracottaLight
                                )
                            }

                            if (step.historicalCaveat.isNotBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Caveat: ${step.historicalCaveat}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontStyle = FontStyle.Italic),
                                    color = TruthLensTerracottaLight
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}
