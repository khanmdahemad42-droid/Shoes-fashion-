package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.HeroAngle
import com.example.data.ShoeEdition
import com.example.data.StudioCatalogRepository
import com.example.ui.components.Interactive3DShowcaseStage
import com.example.ui.components.Spatial3DShoeCard
import com.example.ui.components.StudioMonoBadge
import com.example.ui.theme.LocalStudioColors
import com.example.ui.theme.SplineSansMonoFontFamily
import com.example.ui.viewmodel.StudioUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StudioHomeScreen(
    uiState: StudioUiState,
    onSelectHeroAngle: (HeroAngle) -> Unit,
    onToggleAutoOrbit: () -> Unit,
    onBrowseCatalog: () -> Unit,
    onInspectShoe: (ShoeEdition) -> Unit,
    onOpenCustomBrief: () -> Unit,
    modifier: Modifier = Modifier
) {
    val studioColors = LocalStudioColors.current
    val solarisShoe = StudioCatalogRepository.editions.first { it.id == "ED-014" }
    val aj4Shoe = StudioCatalogRepository.editions.first { it.id == "ED-021" }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Editorial Hero Header + Trust Badges
        item {
            Column(
                modifier = Modifier.widthIn(max = 760.dp).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StudioMonoBadge(
                        text = "PORTLAND STUDIO · 10 EDITIONS LIVE",
                        isAccent = true
                    )
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, studioColors.cardBorder)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Verified,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "4.9/5 Across 38 Pairs",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = SplineSansMonoFontFamily
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                Text(
                    text = "Wearable ink, painted by hand for daily pavement.",
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = "Small-batch leather, suede, and canvas sneakers illustrated with flexible acrylics, heat-set for zero crease cracking, and sealed with weatherproof gallery varnish.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onBrowseCatalog,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = studioColors.charcoal,
                            contentColor = studioColors.onCharcoal
                        ),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
                        modifier = Modifier.testTag("shop_all_button")
                    ) {
                        Text(
                            text = "Shop All 10 Shoes",
                            style = MaterialTheme.typography.labelLarge
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    OutlinedButton(
                        onClick = { onInspectShoe(solarisShoe) },
                        shape = CircleShape,
                        border = BorderStroke(1.dp, studioColors.cardBorder),
                        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
                        modifier = Modifier.testTag("featured_solaris_button")
                    ) {
                        Text(
                            text = "Featured: Solaris High-Top",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Interactive 3D Showcase Stage
        item {
            Interactive3DShowcaseStage(
                localDrawable = uiState.heroAngle.drawableRes,
                remoteUrl = null,
                imageDescription = uiState.heroAngle.caption,
                badgeText = "ED-014 · 6 OF 15 PAIRS LEFT",
                title = "Solaris High-Top",
                subtitle = "By Maya Lin · Full-grain calfskin · US 7–12",
                priceText = "$320",
                autoOrbitEnabled = uiState.autoOrbitEnabled,
                onToggleAutoOrbit = onToggleAutoOrbit,
                selectedAngle = uiState.heroAngle,
                onSelectAngle = onSelectHeroAngle,
                onPrimaryAction = { onInspectShoe(solarisShoe) },
                primaryActionLabel = "Size & Reserve",
                modifier = Modifier.widthIn(max = 760.dp)
            )
        }

        // Studio Trust Metrics Strip
        item {
            Row(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainerLow)
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StudioMetricCell(
                    value = "10–14d",
                    label = "Studio turnaround",
                    modifier = Modifier.weight(1f)
                )
                StudioMetricCell(
                    value = "3-Angle",
                    label = "Proof before ship",
                    modifier = Modifier.weight(1f)
                )
                StudioMetricCell(
                    value = "96%",
                    label = "True-to-size fit",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Spotlight New Addition: Jordan 4 SB Midnight Navy & Gum
        item {
            Column(
                modifier = Modifier.widthIn(max = 760.dp).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "LATEST DROP · JUST ADDED",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = SplineSansMonoFontFamily
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Jordan 4 SB Midnight Navy & Gum",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Text(
                        text = "View all 10",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable(onClick = onBrowseCatalog)
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }

                Spatial3DShoeCard(
                    shoe = aj4Shoe,
                    onInspectClick = { onInspectShoe(aj4Shoe) }
                )
            }
        }

        // 3-Step Studio Process
        item {
            Column(
                modifier = Modifier.widthIn(max = 760.dp).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "STUDIO PROCESS",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = SplineSansMonoFontFamily
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "From Blank Leather to Your Door",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "We prep, paint, heat-cure, and photograph your exact pair in Portland before dispatch.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                ProcessStepCard(
                    stepNum = "01",
                    title = "Select Size & Finish",
                    body = "Choose any of our 10 numbered editions—or request a bespoke palette—with your US size, protective seal, and optional heel initials."
                )
                ProcessStepCard(
                    stepNum = "02",
                    title = "Painted & Heat-Cured",
                    body = "Leather is deglazed, painted in flexible acrylic layers, heat-set at 260°F, and sealed so creases never crack or peel."
                )
                ProcessStepCard(
                    stepNum = "03",
                    title = "3-Angle Proof & Ship",
                    body = "We email high-res studio photos of your finished pair for sign-off before free insured worldwide shipping leaves our bench."
                )
            }
        }

        // Bespoke 1-of-1 Commission Banner
        item {
            Surface(
                modifier = Modifier.widthIn(max = 760.dp).fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = studioColors.charcoal
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "BESPOKE 1-OF-1 COMMISSIONS · 4 SLOTS LEFT FOR JAN",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = SplineSansMonoFontFamily,
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = studioColors.accentYellow
                    )
                    Text(
                        text = "Have a custom colorway, mural motif, or gift brief?",
                        style = MaterialTheme.typography.headlineMedium,
                        color = studioColors.onCharcoal
                    )
                    Text(
                        text = "Send your palette notes or reference moodboard. Maya and our studio artists reply within 24 hours with a sketch mockup and fixed quote.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = studioColors.onCharcoal.copy(alpha = 0.82f)
                    )
                    Button(
                        onClick = onOpenCustomBrief,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = studioColors.accentYellow,
                            contentColor = studioColors.onAccentYellow
                        ),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
                        modifier = Modifier.testTag("banner_commission_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Brush,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Start Custom Brief",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StudioMetricCell(
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontFamily = SplineSansMonoFontFamily
            ),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun ProcessStepCard(
    stepNum: String,
    title: String,
    body: String
) {
    val studioColors = LocalStudioColors.current
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, studioColors.cardBorder)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            Surface(
                shape = CircleShape,
                color = studioColors.accentYellow,
                border = BorderStroke(1.dp, studioColors.charcoal),
                modifier = Modifier.size(38.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = stepNum,
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontFamily = SplineSansMonoFontFamily,
                            fontWeight = FontWeight.Bold
                        ),
                        color = studioColors.onAccentYellow
                    )
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
