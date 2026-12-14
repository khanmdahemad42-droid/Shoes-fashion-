package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.ShoeEdition
import com.example.data.StudioCatalogRepository
import com.example.ui.theme.LocalStudioColors
import com.example.ui.theme.SplineSansMonoFontFamily

@Composable
fun ShoeInspectorAndReserveDialog(
    shoe: ShoeEdition?,
    autoOrbitEnabled: Boolean,
    onToggleAutoOrbit: () -> Unit,
    onDismiss: () -> Unit,
    onSubmitReservation: (
        shoe: ShoeEdition?,
        name: String,
        size: String,
        seal: String,
        initials: String,
        email: String,
        notes: String
    ) -> Unit
) {
    val studioColors = LocalStudioColors.current

    var collectorName by remember { mutableStateOf("") }
    var selectedSize by remember { mutableStateOf("US 10 (EU 44)") }
    var selectedSeal by remember { mutableStateOf(StudioCatalogRepository.sealOptions.first()) }
    var heelInitials by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var validationError by remember { mutableStateOf<String?>(null) }

    val cleanInitials = heelInitials.trim().uppercase().take(3)
    val totalQuoteText = if (shoe != null) {
        val total = shoe.priceUsd + if (cleanInitials.isNotEmpty()) 25 else 0
        "Total: $$total · Free shipping"
    } else {
        if (cleanInitials.isNotEmpty()) "Custom quote (+$25 initials)" else "Fixed quote within 24h"
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        BackHandler(onBack = onDismiss)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.65f))
                .padding(14.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, studioColors.cardBorder)
            ) {
                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = shoe?.let { "EDITION ${it.id} · ${it.stockBadge}" }
                                    ?: "PORTLAND STUDIO · BESPOKE 1-OF-1 BRIEF",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = SplineSansMonoFontFamily
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = shoe?.let { "${it.title} — 3D & Reserve" }
                                    ?: "Start a Custom Commission",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.testTag("modal_close_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Close dialog"
                            )
                        }
                    }

                    // Interactive 3D Stage inside Modal when inspecting a specific shoe
                    if (shoe != null) {
                        Interactive3DShowcaseStage(
                            localDrawable = shoe.localDrawable,
                            remoteUrl = shoe.remoteImageUrl,
                            imageDescription = shoe.title,
                            badgeText = shoe.stockBadge,
                            title = shoe.title,
                            subtitle = "${shoe.artistLine} · ${shoe.sizeRange}",
                            priceText = "$${shoe.priceUsd}",
                            autoOrbitEnabled = autoOrbitEnabled,
                            onToggleAutoOrbit = onToggleAutoOrbit
                        )

                        // Full Shoe Materials & Fit Specs Card
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(1.dp, studioColors.cardBorder)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "MATERIALS & FIT SPECS",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = SplineSansMonoFontFamily,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    ColorSwatchRow(swatches = shoe.paletteSwatches)
                                }
                                Text(
                                    text = "Colorway: ${shoe.colorway}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Materials: ${shoe.materials}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "Fit Note: ${shoe.fitNote}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    // US Size Picker
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Select US Shoe Size",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            StudioCatalogRepository.availableSizes.forEach { sizeOption ->
                                val selected = sizeOption == selectedSize
                                FilterChip(
                                    selected = selected,
                                    onClick = { selectedSize = sizeOption },
                                    label = {
                                        Text(
                                            text = sizeOption,
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontFamily = SplineSansMonoFontFamily
                                            )
                                        )
                                    },
                                    shape = CircleShape,
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = studioColors.accentYellow,
                                        selectedLabelColor = studioColors.onAccentYellow
                                    )
                                )
                            }
                        }
                    }

                    // Protective Seal Picker
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Protective Seal",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            StudioCatalogRepository.sealOptions.forEach { sealOption ->
                                val selected = sealOption == selectedSeal
                                FilterChip(
                                    selected = selected,
                                    onClick = { selectedSeal = sealOption },
                                    label = {
                                        Text(
                                            text = sealOption.substringBefore(" ("),
                                            style = MaterialTheme.typography.labelMedium
                                        )
                                    },
                                    shape = CircleShape,
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = studioColors.charcoal,
                                        selectedLabelColor = studioColors.onCharcoal
                                    ),
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }

                    // Collector Details Inputs
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = collectorName,
                            onValueChange = {
                                collectorName = it
                                validationError = null
                            },
                            label = { Text("Your Name") },
                            placeholder = { Text("Alex Rivera") },
                            singleLine = true,
                            modifier = Modifier
                                .weight(1.3f)
                                .testTag("collector_name_input")
                        )

                        OutlinedTextField(
                            value = heelInitials,
                            onValueChange = { input ->
                                heelInitials = input.uppercase().filter { it.isLetterOrDigit() || it == '.' }.take(3)
                            },
                            label = { Text("Initials (+$25)") },
                            placeholder = { Text("AR") },
                            singleLine = true,
                            modifier = Modifier
                                .weight(0.9f)
                                .testTag("collector_initials_input")
                        )
                    }

                    OutlinedTextField(
                        value = email,
                        onValueChange = {
                            email = it
                            validationError = null
                        },
                        label = { Text("Email for Sketch & 3-Angle Proof") },
                        placeholder = { Text("alex@example.com") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("collector_email_input")
                    )

                    OutlinedTextField(
                        value = notes,
                        onValueChange = { notes = it },
                        label = { Text("Fit or Custom Palette Notes (Optional)") },
                        placeholder = { Text("e.g. Slightly wider forefoot, or custom motif colors...") },
                        minLines = 2,
                        maxLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (validationError != null) {
                        Text(
                            text = validationError!!,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error
                        )
                    }

                    // Footer Total + Submit
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = totalQuoteText,
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontFamily = SplineSansMonoFontFamily
                            ),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = onDismiss,
                                shape = CircleShape
                            ) {
                                Text("Cancel")
                            }
                            Button(
                                onClick = {
                                    when {
                                        collectorName.isBlank() -> validationError = "Please enter your name."
                                        !email.contains("@") || !email.contains(".") -> validationError = "Please enter a valid email for your 3-angle proof."
                                        else -> onSubmitReservation(
                                            shoe,
                                            collectorName,
                                            selectedSize,
                                            selectedSeal,
                                            cleanInitials,
                                            email,
                                            notes
                                        )
                                    }
                                },
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = studioColors.charcoal,
                                    contentColor = studioColors.onCharcoal
                                ),
                                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                                modifier = Modifier.testTag("submit_reservation_button")
                            ) {
                                Text(
                                    text = if (shoe?.isWaitlist == true) "Join Waitlist" else "Reserve Slot",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LookbookLightboxDialog(
    index: Int,
    onStep: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    val entries = StudioCatalogRepository.lookbook
    val entry = entries[index]
    val studioColors = LocalStudioColors.current

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        BackHandler(onBack = onDismiss)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF0C0E0F).copy(alpha = 0.94f))
                .clickable(onClick = onDismiss)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
                    .clickable(enabled = false) {},
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, studioColors.cardBorder)
            ) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${entry.wearerName} · ${entry.sizeBadge}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${entry.editionTitle} (${index + 1} of ${entries.size})",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = SplineSansMonoFontFamily
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Close photo viewer"
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(4f / 3f)
                            .background(MaterialTheme.colorScheme.surfaceContainer)
                    ) {
                        StudioShoeImage(
                            localDrawable = entry.localDrawable,
                            remoteUrl = entry.remoteImageUrl,
                            contentDescription = "${entry.wearerName} wearing ${entry.editionTitle}",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )

                        Surface(
                            onClick = { onStep(-1) },
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.92f),
                            border = BorderStroke(1.dp, studioColors.cardBorder),
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(12.dp)
                                .size(44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.ChevronLeft,
                                    contentDescription = "Previous photo"
                                )
                            }
                        }

                        Surface(
                            onClick = { onStep(1) },
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.92f),
                            border = BorderStroke(1.dp, studioColors.cardBorder),
                            modifier = Modifier
                                .align(Alignment.CenterEnd)
                                .padding(12.dp)
                                .size(44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.ChevronRight,
                                    contentDescription = "Next photo"
                                )
                            }
                        }
                    }

                    Text(
                        text = entry.quote,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}
