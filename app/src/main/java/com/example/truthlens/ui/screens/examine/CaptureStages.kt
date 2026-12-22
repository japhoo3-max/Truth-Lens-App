package com.example.truthlens.ui.screens.examine

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.truthlens.TruthLensViewModel
import com.example.truthlens.data.model.Investigation
import com.example.truthlens.domain.ai.AiExecutionMode
import com.example.truthlens.ui.components.*
import com.example.ui.theme.*

// ---------------- STAGE 1: CLAIM CAPTURE ----------------
@Composable
fun Stage1Capture(
    viewModel: TruthLensViewModel,
    claimInputText: String,
    inputMode: String
) {
    val modes = listOf("Type", "Speak", "Screenshot", "Share")
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val aiStatusMessage by viewModel.aiStatusMessage.collectAsState()
    val aiExecutionMode by viewModel.aiExecutionMode.collectAsState()

    if (isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            LoadingState(
                statusMessage = aiStatusMessage ?: "Examining the claim...",
                subtext = "Executing modular operations: extraction, context, worldview, and canonical verification"
            )
        }
        return
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LensHeader(
                categoryLabel = "STEP 1 OF 14",
                title = "WHAT HAVE YOU HEARD?",
                subtitle = "Bring the claim exactly as you encountered it. We will slow down, examine its assertions, and test its foundations together."
            )
        }

        // AI Engine Execution Mode Selector
        item {
            DiscerningCard(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                borderColor = TruthLensGold.copy(alpha = 0.35f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = TruthLensGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "DISCERNMENT ENGINE",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = TruthLensGold
                        )
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "gemini-3.8-flash",
                            style = MaterialTheme.typography.labelSmall,
                            color = TruthLensGoldLight,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AiExecutionMode.values().forEach { mode ->
                        val selected = mode == aiExecutionMode
                        FilterChip(
                            selected = selected,
                            onClick = { viewModel.setAiExecutionMode(mode) },
                            label = { Text(mode.label, style = MaterialTheme.typography.labelSmall) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = TruthLensGold,
                                selectedLabelColor = TruthLensNavyDark
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = aiExecutionMode.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (errorMessage != null) {
            item {
                ErrorState(
                    title = "Notice from Engine",
                    message = errorMessage ?: "Unknown error",
                    onRetry = { viewModel.analyzeCurrentClaim(inputMode) },
                    onGoBack = { viewModel.clearError() }
                )
            }
        }

        // Capture Mode Selector
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                modes.forEach { mode ->
                    val selected = mode == inputMode
                    FilterChip(
                        selected = selected,
                        onClick = { viewModel.onInputModeSelected(mode) },
                        label = { Text(mode) },
                        leadingIcon = {
                            when (mode) {
                                "Type" -> Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                                "Speak" -> Icon(Icons.Default.Mic, contentDescription = null, modifier = Modifier.size(16.dp))
                                "Screenshot" -> Icon(Icons.Default.Image, contentDescription = null, modifier = Modifier.size(16.dp))
                                "Share" -> Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                                else -> null
                            }
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = TruthLensGold,
                            selectedLabelColor = TruthLensNavyDark,
                            selectedLeadingIconColor = TruthLensNavyDark
                        )
                    )
                }
            }
        }

        when (inputMode) {
            "Type" -> {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedTextField(
                            value = claimInputText,
                            onValueChange = { viewModel.onClaimTextChanged(it) },
                            label = { Text("Claim or Teaching Text") },
                            placeholder = { Text("Type or paste what you heard...") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 160.dp)
                                .testTag("claim_input_field"),
                            shape = RoundedCornerShape(12.dp)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            Text(
                                text = "${claimInputText.length} characters",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
            "Speak" -> {
                item {
                    DiscerningCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                        Text(
                            text = "VOICE INPUT CAPTURE",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = TruthLensGoldLight
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Dictate a teaching or conversation snippet. Speech-to-text input is cleanly presented as raw source material for you to review and edit before investigation begins.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        PrimaryButton(
                            text = "SIMULATE VOICE INPUT",
                            onClick = {
                                viewModel.onClaimTextChanged("The Bible teaches that everyone has a divine nature within and salvation is waking up to it.")
                            },
                            leadingIcon = Icons.Default.Mic,
                            modifier = Modifier.fillMaxWidth(),
                            testTag = "voice_transcribe_button"
                        )
                    }
                }
            }
            "Screenshot" -> {
                item {
                    DiscerningCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                        Text(
                            text = "SCREENSHOT / IMAGE PICKER",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = TruthLensGoldLight
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Import a screenshot from social media, messaging, or books. Truth Lens extracts the text while isolating untrusted external content from system rules.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        PrimaryButton(
                            text = "SIMULATE SCREENSHOT OCR",
                            onClick = {
                                viewModel.onClaimTextChanged("Jesus came to reveal that Yahweh was not the true God.")
                            },
                            leadingIcon = Icons.Default.PhotoLibrary,
                            modifier = Modifier.fillMaxWidth(),
                            testTag = "screenshot_ocr_button"
                        )
                    }
                }
            }
            "Share" -> {
                item {
                    DiscerningCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                        Text(
                            text = "ANDROID SYSTEM SHARE TARGET",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = TruthLensSlateBlueLight
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Prepared architecture for Android Share Sheet integration. When reading articles or messages in external apps, tapping 'Share to Truth Lens' sends the text straight to this capture field.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        PrimaryButton(
                            text = "LOAD SHARED TEXT EXAMPLE",
                            onClick = {
                                viewModel.onClaimTextChanged("The God of the Old Testament was angry and vindictive, whereas Jesus brought an entirely different gospel of pure unconditional love.")
                            },
                            leadingIcon = Icons.Default.Share,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }

        // Quick Sample Claims
        item {
            SectionHeader(title = "OR CHOOSE A DEVELOPMENT SAMPLE CLAIM")
            Spacer(modifier = Modifier.height(4.dp))
        }

        val samples = listOf(
            "The Old Testament God was harsh and judgmental, but Jesus revealed a completely different God of love.",
            "The Bible teaches that salvation means discovering the divine nature within yourself.",
            "Jesus rejected the God of the Old Testament.",
            "The Trinity is explicitly stated in one isolated verse.",
            "Every spiritual experience is direct evidence of God."
        )

        items(samples) { sample ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.loadSampleClaim(sample) },
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
            ) {
                Text(
                    text = sample,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        item {
            PrimaryButton(
                text = "CONTINUE",
                onClick = {
                    viewModel.analyzeCurrentClaim(inputMode)
                    viewModel.goToStep(2)
                },
                enabled = claimInputText.isNotBlank(),
                trailingIcon = Icons.AutoMirrored.Filled.ArrowForward,
                modifier = Modifier.fillMaxWidth(),
                testTag = "submit_claim_button"
            )
        }
    }
}

// ---------------- STAGE 2: CLAIM CONFIRMATION ----------------
@Composable
fun Stage2Confirmation(viewModel: TruthLensViewModel, investigation: Investigation?) {
    if (investigation == null) return

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LensHeader(
                categoryLabel = "STEP 2 OF 14",
                title = "IS THIS WHAT YOU WANT TO EXAMINE?",
                subtitle = "Confirm the submitted claim. Truth Lens clearly preserves your source material as untrusted input distinct from analysis."
            )
        }

        item {
            ClaimCard(
                claimText = investigation.rawInput,
                sourceType = investigation.sourceMaterialType,
                isFlagshipDemo = investigation.isFlagshipDemo
            )
        }

        item {
            Text(
                text = "IDENTIFIED ASSERTIONS (${investigation.subclaims.size})",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Complex spiritual claims usually contain multiple assertions. Select your primary focal subclaim:",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        itemsIndexed(investigation.subclaims) { index, sc ->
            val isSelected = sc.isSelected
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.selectSubclaim(index) },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) TruthLensNavyCard else MaterialTheme.colorScheme.surfaceVariant
                ),
                border = BorderStroke(
                    if (isSelected) 2.dp else 1.dp,
                    if (isSelected) TruthLensGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                )
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    RadioButton(
                        selected = isSelected,
                        onClick = { viewModel.selectSubclaim(index) },
                        colors = RadioButtonDefaults.colors(selectedColor = TruthLensGold)
                    )
                    Column {
                        Text(
                            text = "Subclaim ${index + 1}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (isSelected) TruthLensGoldLight else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = sc.statement,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (sc.rationale.isNotBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = sc.rationale,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                PrimaryButton(
                    text = "YES — EXAMINE",
                    onClick = { viewModel.goToStep(3) },
                    trailingIcon = Icons.AutoMirrored.Filled.ArrowForward,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "confirm_examine_button"
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SecondaryButton(
                        text = "EDIT CLAIM",
                        onClick = { viewModel.goToStep(1) },
                        leadingIcon = Icons.Default.Edit,
                        modifier = Modifier.weight(1f),
                        testTag = "edit_claim_button"
                    )
                    SecondaryButton(
                        text = "START OVER",
                        onClick = { viewModel.startOver() },
                        leadingIcon = Icons.Default.Refresh,
                        modifier = Modifier.weight(1f),
                        testTag = "start_over_button"
                    )
                }
            }
        }
    }
}

// ---------------- STAGE 3: CLAIM PEEL ----------------
@Composable
fun Stage3Peel(viewModel: TruthLensViewModel, investigation: Investigation?) {
    if (investigation == null) return

    var editingIndex by remember { mutableStateOf<Int?>(null) }
    var editingText by remember { mutableStateOf("") }
    var newSubclaimText by remember { mutableStateOf("") }
    var showAddDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            LensHeader(
                categoryLabel = "STEP 3 OF 14",
                title = "PEEL THE CLAIM",
                subtitle = "Complex claims often contain several claims underneath them. You can edit, add, split, merge, or remove subclaims."
            )
        }

        item {
            SectionHeader(title = "MAIN CLAIM")
            Spacer(modifier = Modifier.height(4.dp))
            ClaimCard(
                claimText = investigation.rawInput,
                sourceType = investigation.sourceMaterialType,
                isFlagshipDemo = investigation.isFlagshipDemo
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "DISSECTED SUBCLAIMS (${investigation.subclaims.size})",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                TextButton(onClick = { showAddDialog = true }) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Add Subclaim", color = TruthLensGold)
                }
            }
        }

        itemsIndexed(investigation.subclaims) { index, sc ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.selectSubclaim(index) },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (sc.isSelected) TruthLensNavyCard else MaterialTheme.colorScheme.surfaceVariant
                ),
                border = BorderStroke(
                    if (sc.isSelected) 2.dp else 1.dp,
                    if (sc.isSelected) TruthLensGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                )
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Subclaim ${index + 1}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (sc.isSelected) TruthLensGoldLight else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (sc.isSelected) {
                            Text(
                                text = "ACTIVE FOCUS",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = TruthLensGold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = sc.statement,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Subclaim manipulation actions: Edit, Split, Merge, Remove
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                editingIndex = index
                                editingText = sc.statement
                            },
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                            modifier = Modifier.height(32.dp)
                        ) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit", modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Edit", style = MaterialTheme.typography.labelSmall)
                        }

                        OutlinedButton(
                            onClick = { viewModel.splitSubclaim(index) },
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                            modifier = Modifier.height(32.dp)
                        ) {
                            Icon(Icons.Default.CallSplit, contentDescription = "Split", modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Split", style = MaterialTheme.typography.labelSmall)
                        }

                        if (index < investigation.subclaims.size - 1) {
                            OutlinedButton(
                                onClick = { viewModel.mergeSubclaimWithNext(index) },
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                modifier = Modifier.height(32.dp)
                            ) {
                                Icon(Icons.Default.CallMerge, contentDescription = "Merge", modifier = Modifier.size(12.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Merge", style = MaterialTheme.typography.labelSmall)
                            }
                        }

                        if (investigation.subclaims.size > 1) {
                            OutlinedButton(
                                onClick = { viewModel.removeSubclaim(index) },
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                modifier = Modifier.height(32.dp)
                            ) {
                                Icon(Icons.Default.DeleteOutline, contentDescription = "Remove", modifier = Modifier.size(12.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Remove", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            }
        }

        // Section: POSSIBLE ASSUMPTIONS
        item {
            ExpandableCard(
                title = "POSSIBLE ASSUMPTIONS",
                subtitle = "${investigation.hiddenAssumptions.size} underlying premises detected",
                initiallyExpanded = true
            ) {
                investigation.hiddenAssumptions.forEach { assumption ->
                    Row(
                        modifier = Modifier.padding(vertical = 4.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Visibility,
                            contentDescription = null,
                            tint = TruthLensSlateBlueLight,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = assumption,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Section: TERMS THAT MAY NEED DEFINITION
        item {
            ExpandableCard(
                title = "TERMS THAT MAY NEED DEFINITION",
                subtitle = "${investigation.definitions.size} ambiguous or theological terms identified",
                initiallyExpanded = true
            ) {
                investigation.definitions.forEach { def ->
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = def.term,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = TruthLensGoldLight
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = def.originalLanguage,
                                style = MaterialTheme.typography.labelSmall,
                                color = TruthLensSlateBlueLight
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = def.contextualMeaning,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        item {
            PrimaryButton(
                text = "CONTINUE TO WORDS MATTER",
                onClick = { viewModel.goToStep(4) },
                trailingIcon = Icons.AutoMirrored.Filled.ArrowForward,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }

    // Edit Subclaim Dialog
    if (editingIndex != null) {
        AlertDialog(
            onDismissRequest = { editingIndex = null },
            title = { Text("Edit Subclaim") },
            text = {
                OutlinedTextField(
                    value = editingText,
                    onValueChange = { editingText = it },
                    label = { Text("Subclaim Statement") },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(onClick = {
                    editingIndex?.let { viewModel.editSubclaim(it, editingText) }
                    editingIndex = null
                }) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { editingIndex = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Add Subclaim Dialog
    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Add Subclaim") },
            text = {
                OutlinedTextField(
                    value = newSubclaimText,
                    onValueChange = { newSubclaimText = it },
                    label = { Text("Subclaim statement") },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(onClick = {
                    viewModel.addSubclaim(newSubclaimText)
                    newSubclaimText = ""
                    showAddDialog = false
                }) {
                    Text("Add")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
