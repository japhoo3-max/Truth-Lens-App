package com.example.truthlens.ui.screens.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.truthlens.TruthLensViewModel
import com.example.truthlens.ui.components.*
import com.example.ui.theme.*

@Composable
fun HomeScreen(
    viewModel: TruthLensViewModel,
    onNavigateToExamine: () -> Unit,
    onNavigateToBerean: () -> Unit,
    onNavigateToAtlas: () -> Unit,
    onNavigateToInvestigations: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeInvestigation by viewModel.activeInvestigation.collectAsState()
    val allInvestigations by viewModel.allInvestigations.collectAsState()
    val skills by viewModel.skills.collectAsState()
    val challenges by viewModel.challenges.collectAsState()
    val dailyChallenge = challenges.firstOrNull()

    Scaffold(
        topBar = {
            TruthLensTopBar(
                title = "Truth Lens™",
                subtitle = "Learn to discern. Test what you hear.",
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
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Hero Section
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    border = BorderStroke(1.dp, TruthLensGold.copy(alpha = 0.35f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        TruthLensNavyCard,
                                        MaterialTheme.colorScheme.surfaceVariant
                                    )
                                )
                            )
                            .padding(20.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .clip(CircleShape)
                                        .background(TruthLensGold)
                                )
                                Text(
                                    text = "DISCERNMENT WORKSPACE",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        letterSpacing = 1.2.sp,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = TruthLensGold
                                )
                            }

                            Text(
                                text = "WHAT HAVE YOU HEARD?",
                                style = MaterialTheme.typography.displayMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Text(
                                text = "Bring a teaching, claim, interpretation, or spiritual idea. Let's examine it together.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            // Primary Action: EXAMINE A CLAIM
                            PrimaryButton(
                                text = "EXAMINE A CLAIM",
                                onClick = onNavigateToExamine,
                                leadingIcon = Icons.Default.Search,
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "examine_claim_button"
                            )

                            // Secondary Actions: BEREAN LAB & EXPLORE THE ATLAS
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                SecondaryButton(
                                    text = "BEREAN LAB",
                                    onClick = onNavigateToBerean,
                                    leadingIcon = Icons.Default.Science,
                                    modifier = Modifier.weight(1f),
                                    testTag = "hero_berean_button"
                                )
                                SecondaryButton(
                                    text = "EXPLORE ATLAS",
                                    onClick = onNavigateToAtlas,
                                    leadingIcon = Icons.Default.Hub,
                                    modifier = Modifier.weight(1f),
                                    testTag = "hero_atlas_button"
                                )
                            }
                        }
                    }
                }
            }

            // Flagship Demonstration Card
            item {
                DiscerningCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("flagship_demo_card"),
                    containerColor = Color(0xFF161F2C),
                    borderColor = TruthLensGold.copy(alpha = 0.5f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        DemoBadge()
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "14 STAGES",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Are There Two Gods in the Bible?",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Testing the claim that the God revealed in the Old Testament differs from the God revealed by Jesus.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    PrimaryButton(
                        text = "START DEMO INVESTIGATION",
                        onClick = {
                            viewModel.startFlagshipDemo()
                            onNavigateToExamine()
                        },
                        trailingIcon = Icons.AutoMirrored.Filled.ArrowForward,
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "start_demo_button"
                    )
                }
            }

            // Section: CONTINUE LEARNING
            item {
                SectionHeader(
                    title = "CONTINUE LEARNING",
                    actionText = if (allInvestigations.isNotEmpty()) "View All (${allInvestigations.size})" else null,
                    onActionClick = onNavigateToInvestigations
                )
                Spacer(modifier = Modifier.height(8.dp))

                if (allInvestigations.isEmpty()) {
                    EmptyState(
                        title = "NO INVESTIGATIONS YET",
                        description = "Your saved discernment investigations will appear here.",
                        actionText = "EXAMINE YOUR FIRST CLAIM",
                        onActionClick = onNavigateToExamine
                    )
                } else {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(allInvestigations) { inv ->
                            Card(
                                modifier = Modifier
                                    .width(260.dp)
                                    .clickable {
                                        viewModel.openInvestigation(inv.id)
                                        onNavigateToExamine()
                                    },
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                                ),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    inv.activeAssessment?.category?.let { cat ->
                                        AssessmentPill(category = cat)
                                        Spacer(modifier = Modifier.height(8.dp))
                                    }

                                    Text(
                                        text = inv.title,
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text(
                                        text = "Stage ${inv.currentStep} of 14",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Section: DAILY BEREAN
            if (dailyChallenge != null) {
                item {
                    DiscerningCard(
                        modifier = Modifier.fillMaxWidth(),
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        borderColor = TruthLensSage.copy(alpha = 0.4f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lightbulb,
                                contentDescription = null,
                                tint = TruthLensGold,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "DAILY BEREAN CHALLENGE",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                ),
                                color = TruthLensGoldLight
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = dailyChallenge.title,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "\"${dailyChallenge.scenario}\"",
                            style = MaterialTheme.typography.bodyMedium.copy(fontStyle = androidx.compose.ui.text.font.FontStyle.Italic),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = dailyChallenge.question,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        SecondaryButton(
                            text = "PRACTICE IN BEREAN LAB",
                            onClick = onNavigateToBerean,
                            trailingIcon = Icons.AutoMirrored.Filled.ArrowForward,
                            modifier = Modifier.fillMaxWidth(),
                            testTag = "daily_berean_button"
                        )
                    }
                }
            }

            // Section: YOUR DISCERNMENT SKILLS
            item {
                DiscerningCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "YOUR DISCERNMENT SKILLS",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Learning progress, not conformity",
                            style = MaterialTheme.typography.labelSmall,
                            color = TruthLensGoldLight
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    skills.forEach { skill ->
                        Column(modifier = Modifier.padding(vertical = 4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = skill.name,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${skill.score}%",
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                    color = TruthLensGold
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = { skill.score / 100f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(CircleShape),
                                color = TruthLensGold,
                                trackColor = MaterialTheme.colorScheme.surface
                            )
                        }
                    }
                }
            }
        }
    }
}
