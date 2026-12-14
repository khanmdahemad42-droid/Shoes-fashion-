package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.ReceiptLong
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.SlotReservation
import com.example.ui.components.StudioMonoBadge
import com.example.ui.theme.LocalStudioColors
import com.example.ui.theme.SplineSansMonoFontFamily
import com.example.ui.viewmodel.StudioUiState

@Composable
fun ReservationsScreen(
    uiState: StudioUiState,
    onOpenCustomBrief: () -> Unit,
    onBrowseCatalog: () -> Unit,
    modifier: Modifier = Modifier
) {
    val studioColors = LocalStudioColors.current

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier.widthIn(max = 760.dp).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "PORTLAND STUDIO QUEUE",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = SplineSansMonoFontFamily
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Your Reserved Slots & Briefs",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Track your studio slot requests, selected US size, protective seal finish, and 3-angle proof dispatch status.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Row(
                    modifier = Modifier.padding(top = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onOpenCustomBrief,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = studioColors.accentYellow,
                            contentColor = studioColors.onAccentYellow
                        ),
                        border = BorderStroke(1.dp, studioColors.charcoal),
                        modifier = Modifier.testTag("slots_new_brief_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Brush,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "New 1-of-1 Brief",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }

                    OutlinedButton(
                        onClick = onBrowseCatalog,
                        shape = CircleShape,
                        border = BorderStroke(1.dp, studioColors.cardBorder)
                    ) {
                        Text(
                            text = "Browse 10 Editions",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        if (uiState.reservations.isEmpty()) {
            item {
                Surface(
                    modifier = Modifier
                        .widthIn(max = 760.dp)
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, studioColors.cardBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ReceiptLong,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(40.dp)
                        )
                        Text(
                            text = "No studio slots reserved yet",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Pick any of our 10 numbered silhouettes—like the Jordan 4 SB Navy & Gum—or submit a custom 1-of-1 commission brief to receive your studio reference code.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            items(uiState.reservations, key = { it.refCode }) { reservation ->
                ReservationTicketCard(
                    reservation = reservation,
                    modifier = Modifier.widthIn(max = 760.dp)
                )
            }
        }
    }
}

@Composable
private fun ReservationTicketCard(
    reservation: SlotReservation,
    modifier: Modifier = Modifier
) {
    val studioColors = LocalStudioColors.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, studioColors.cardBorder)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StudioMonoBadge(
                    text = reservation.refCode,
                    isAccent = true
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "PROOF QUEUED",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = SplineSansMonoFontFamily
                        ),
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            }

            Text(
                text = reservation.subject,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = "${reservation.shoeSize} · ${reservation.sealFinish}" +
                    (if (reservation.heelInitials.isNotEmpty()) " · Initials \"${reservation.heelInitials}\"" else "") +
                    (reservation.totalUsd?.let { " · $$it" } ?: " · Custom quote within 24h"),
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontFamily = SplineSansMonoFontFamily
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (reservation.notes.isNotEmpty()) {
                Text(
                    text = "Notes: ${reservation.notes}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Text(
                text = "Reserved for ${reservation.collectorName} · Proof sent to ${reservation.email}",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = SplineSansMonoFontFamily
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
