package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.components.LookbookLightboxDialog
import com.example.ui.components.ShoeInspectorAndReserveDialog
import com.example.ui.screens.CatalogScreen
import com.example.ui.screens.LookbookFitScreen
import com.example.ui.screens.ReservationsScreen
import com.example.ui.screens.StudioHomeScreen
import com.example.ui.theme.CanvasAndTreadTheme
import com.example.ui.theme.LocalStudioColors
import com.example.ui.theme.SplineSansMonoFontFamily
import com.example.ui.viewmodel.StudioViewModel

const val ROUTE_STUDIO = "studio"
const val ROUTE_CATALOG = "catalog"
const val ROUTE_LOOKBOOK = "lookbook"
const val ROUTE_SLOTS = "slots"

data class StudioNavItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val studioNavItems = listOf(
    StudioNavItem(ROUTE_STUDIO, "Studio", Icons.Filled.Home, Icons.Outlined.Home),
    StudioNavItem(ROUTE_CATALOG, "Shoes (10)", Icons.Filled.GridView, Icons.Outlined.GridView),
    StudioNavItem(ROUTE_LOOKBOOK, "Fit & Reviews", Icons.Filled.People, Icons.Outlined.People),
    StudioNavItem(ROUTE_SLOTS, "My Slots", Icons.Filled.ReceiptLong, Icons.Outlined.ReceiptLong)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CanvasAndTreadTheme {
                CanvasAndTreadApp()
            }
        }
    }
}

@Composable
fun CanvasAndTreadApp(
    viewModel: StudioViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ROUTE_STUDIO
    val studioColors = LocalStudioColors.current

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWideScreen = maxWidth >= 700.dp

        Scaffold(
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                StudioTopHeader(
                    onLogoClick = { navigateToTab(ROUTE_STUDIO) },
                    onCustomInquiryClick = viewModel::openCustomBrief
                )
            },
            bottomBar = {
                if (!isWideScreen) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                        tonalElevation = 0.dp
                    ) {
                        studioNavItems.forEach { item ->
                            val selected = currentRoute == item.route
                            val badgeCount = if (item.route == ROUTE_SLOTS) uiState.reservations.size else 0
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(item.route) },
                                icon = {
                                    BadgedBox(
                                        badge = {
                                            if (badgeCount > 0) {
                                                Badge(
                                                    containerColor = studioColors.accentYellow,
                                                    contentColor = studioColors.onAccentYellow
                                                ) {
                                                    Text("$badgeCount")
                                                }
                                            }
                                        }
                                    ) {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = item.label
                                        )
                                    }
                                },
                                label = {
                                    Text(
                                        text = item.label,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = studioColors.onAccentYellow,
                                    selectedTextColor = MaterialTheme.colorScheme.onSurface,
                                    indicatorColor = studioColors.accentYellow,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("nav_${item.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isWideScreen) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        studioNavItems.forEach { item ->
                            val selected = currentRoute == item.route
                            val badgeCount = if (item.route == ROUTE_SLOTS) uiState.reservations.size else 0
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(item.route) },
                                icon = {
                                    BadgedBox(
                                        badge = {
                                            if (badgeCount > 0) {
                                                Badge(
                                                    containerColor = studioColors.accentYellow,
                                                    contentColor = studioColors.onAccentYellow
                                                ) {
                                                    Text("$badgeCount")
                                                }
                                            }
                                        }
                                    ) {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = item.label
                                        )
                                    }
                                },
                                label = { Text(item.label) }
                            )
                        }
                    }
                }

                Column(modifier = Modifier.weight(1f).fillMaxSize()) {
                    // Live Confirmation Banner matching Homepage.html's confirm-banner
                    AnimatedVisibility(visible = uiState.latestConfirmation != null) {
                        uiState.latestConfirmation?.let { confirmation ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                shape = RoundedCornerShape(14.dp),
                                color = studioColors.accentYellow,
                                border = BorderStroke(1.dp, studioColors.charcoal)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            viewModel.dismissLatestConfirmation()
                                            navigateToTab(ROUTE_SLOTS)
                                        }
                                        .padding(horizontal = 14.dp, vertical = 10.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "Reserved for ${confirmation.collectorName} (${confirmation.refCode})",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = studioColors.onAccentYellow
                                        )
                                        Text(
                                            text = "${confirmation.subject} · ${confirmation.shoeSize}",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontFamily = SplineSansMonoFontFamily
                                            ),
                                            color = studioColors.onAccentYellow
                                        )
                                    }
                                    IconButton(onClick = viewModel::dismissLatestConfirmation) {
                                        Icon(
                                            imageVector = Icons.Filled.Close,
                                            contentDescription = "Dismiss confirmation",
                                            tint = studioColors.onAccentYellow
                                        )
                                    }
                                }
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = ROUTE_STUDIO,
                        modifier = Modifier.weight(1f).fillMaxWidth()
                    ) {
                        composable(ROUTE_STUDIO) {
                            StudioHomeScreen(
                                uiState = uiState,
                                onSelectHeroAngle = viewModel::selectHeroAngle,
                                onToggleAutoOrbit = viewModel::toggleAutoOrbit,
                                onBrowseCatalog = { navigateToTab(ROUTE_CATALOG) },
                                onInspectShoe = viewModel::openShoeInspector,
                                onOpenCustomBrief = viewModel::openCustomBrief
                            )
                        }
                        composable(ROUTE_CATALOG) {
                            CatalogScreen(
                                uiState = uiState,
                                isWideLayout = isWideScreen,
                                onSearchChange = viewModel::updateSearchQuery,
                                onSelectFilter = viewModel::selectFilter,
                                onSelectSort = viewModel::selectSort,
                                onResetFilters = viewModel::resetFilters,
                                onInspectShoe = viewModel::openShoeInspector
                            )
                        }
                        composable(ROUTE_LOOKBOOK) {
                            LookbookFitScreen(
                                onOpenLightbox = viewModel::openLightbox
                            )
                        }
                        composable(ROUTE_SLOTS) {
                            ReservationsScreen(
                                uiState = uiState,
                                onOpenCustomBrief = viewModel::openCustomBrief,
                                onBrowseCatalog = { navigateToTab(ROUTE_CATALOG) }
                            )
                        }
                    }
                }
            }
        }

        // Shoe 3D Inspector & Reservation Modal
        val activeShoe = uiState.inspectingShoe
        if (activeShoe != null || uiState.showCustomBriefModal) {
            ShoeInspectorAndReserveDialog(
                shoe = activeShoe,
                autoOrbitEnabled = uiState.autoOrbitEnabled,
                onToggleAutoOrbit = viewModel::toggleAutoOrbit,
                onDismiss = {
                    viewModel.closeShoeInspector()
                    viewModel.closeCustomBrief()
                },
                onSubmitReservation = { shoe, name, size, seal, initials, email, notes ->
                    viewModel.submitReservation(shoe, name, size, seal, initials, email, notes)
                }
            )
        }

        // Lookbook Lightbox Overlay
        uiState.lightboxIndex?.let { idx ->
            LookbookLightboxDialog(
                index = idx,
                onStep = viewModel::stepLightbox,
                onDismiss = viewModel::closeLightbox
            )
        }
    }
}

@Composable
private fun StudioTopHeader(
    onLogoClick: () -> Unit,
    onCustomInquiryClick: () -> Unit
) {
    val studioColors = LocalStudioColors.current
    Surface(
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
        border = BorderStroke(1.dp, studioColors.cardBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable(onClick = onLogoClick)
                    .padding(end = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = studioColors.accentYellow,
                    border = BorderStroke(1.dp, studioColors.charcoal),
                    modifier = Modifier.size(38.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.Brush,
                            contentDescription = "Canvas & Tread logo",
                            tint = studioColors.onAccentYellow,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Text(
                    text = "Canvas & Tread",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Button(
                onClick = onCustomInquiryClick,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = studioColors.charcoal,
                    contentColor = studioColors.onCharcoal
                ),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                modifier = Modifier.testTag("header_custom_inquiry_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.EditNote,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Custom Inquiry",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }
        }
    }
}
