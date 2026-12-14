package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.LookbookEntry
import com.example.data.SizingRow
import com.example.data.StudioCatalogRepository
import com.example.data.WearerReview
import com.example.ui.components.StudioMonoBadge
import com.example.ui.components.StudioShoeImage
import com.example.ui.theme.LocalStudioColors
import com.example.ui.theme.SplineSansMonoFontFamily

@Composable
fun LookbookFitScreen(
    onOpenLightbox: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val studioColors = LocalStudioColors.current

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Lookbook Header
        item {
            Column(
                modifier = Modifier.widthIn(max = 840.dp).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "REAL WEARERS · REAL CREASES",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = SplineSansMonoFontFamily
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "People & Fit Lookbook",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Every pair is tested on real streets—never kept in a glass box. Tap any lookbook card to inspect wear in full-screen 3D tilt.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Lookbook Cards
        items(StudioCatalogRepository.lookbook.indices.toList()) { idx ->
            val entry = StudioCatalogRepository.lookbook[idx]
            LookbookCard(
                entry = entry,
                index = idx,
                isPrimary = idx == 0,
                onClick = { onOpenLightbox(idx) },
                modifier = Modifier.widthIn(max = 840.dp)
            )
        }

        // Sizing Guide Table
        item {
            Column(
                modifier = Modifier.widthIn(max = 840.dp).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "STUDIO SIZING & FIT GUIDE",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = SplineSansMonoFontFamily
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "True-to-Size Breakdown (96% Fit Rate)",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, studioColors.cardBorder)
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surfaceContainer)
                                .padding(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = "US",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = SplineSansMonoFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier.weight(0.9f)
                            )
                            Text(
                                text = "EU",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = SplineSansMonoFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier.weight(0.9f)
                            )
                            Text(
                                text = "CM",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = SplineSansMonoFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = "FIT NOTE",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = SplineSansMonoFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier.weight(1.7f)
                            )
                        }

                        StudioCatalogRepository.sizingRows.forEachIndexed { idx, row ->
                            SizingTableRowItem(row = row)
                            if (idx < StudioCatalogRepository.sizingRows.lastIndex) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(1.dp)
                                        .background(studioColors.cardBorder.copy(alpha = 0.6f))
                                )
                            }
                        }
                    }
                }
            }
        }

        // Verified Reviews Section
        item {
            Column(
                modifier = Modifier.widthIn(max = 840.dp).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "VERIFIED COLLECTOR NOTES",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = SplineSansMonoFontFamily
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "4.9/5 Across 38 Delivered Pairs",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        items(StudioCatalogRepository.reviews) { review ->
            WearerReviewCard(
                review = review,
                modifier = Modifier.widthIn(max = 840.dp)
            )
        }
    }
}

@Composable
private fun LookbookCard(
    entry: LookbookEntry,
    index: Int,
    isPrimary: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val studioColors = LocalStudioColors.current

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag("lookbook_card_$index"),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, studioColors.cardBorder)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 10f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainer)
            ) {
                StudioShoeImage(
                    localDrawable = entry.localDrawable,
                    remoteUrl = entry.remoteImageUrl,
                    contentDescription = "${entry.wearerName} wearing ${entry.editionTitle}",
                    modifier = Modifier.fillMaxSize()
                )
                Surface(
                    shape = CircleShape,
                    color = studioColors.charcoal.copy(alpha = 0.84f),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ZoomIn,
                            contentDescription = "Zoom lookbook photo",
                            tint = studioColors.accentYellow,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "INSPECT",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = SplineSansMonoFontFamily
                            ),
                            color = studioColors.onCharcoal
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = entry.wearerName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                StudioMonoBadge(
                    text = entry.sizeBadge,
                    isAccent = isPrimary
                )
            }

            Text(
                text = entry.quote,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(studioColors.cardBorder.copy(alpha = 0.7f))
            )

            Text(
                text = entry.footerMeta,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = SplineSansMonoFontFamily
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SizingTableRowItem(row: SizingRow) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = row.usSize,
            style = MaterialTheme.typography.labelMedium.copy(
                fontFamily = SplineSansMonoFontFamily
            ),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(0.9f)
        )
        Text(
            text = row.euSize,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontFamily = SplineSansMonoFontFamily
            ),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(0.9f)
        )
        Text(
            text = row.footCm,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontFamily = SplineSansMonoFontFamily
            ),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = row.recommendation,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1.7f)
        )
    }
}

@Composable
private fun WearerReviewCard(
    review: WearerReview,
    modifier: Modifier = Modifier
) {
    val studioColors = LocalStudioColors.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, studioColors.cardBorder)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = review.reviewer,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${review.edition} · ${review.sizeWorn}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = SplineSansMonoFontFamily
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    repeat(review.rating) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Text(
                text = "“${review.comment}”",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = "Verified owner · ${review.monthsWorn} of street wear",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = SplineSansMonoFontFamily
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
