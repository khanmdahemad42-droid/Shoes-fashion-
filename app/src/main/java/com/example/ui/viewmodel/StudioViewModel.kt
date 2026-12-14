package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.CatalogFilter
import com.example.data.CatalogSort
import com.example.data.HeroAngle
import com.example.data.ShoeEdition
import com.example.data.ShoeSilhouette
import com.example.data.SlotReservation
import com.example.data.StudioCatalogRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.random.Random

data class StudioUiState(
    val heroAngle: HeroAngle = HeroAngle.STUDIO,
    val autoOrbitEnabled: Boolean = true,
    val searchQuery: String = "",
    val selectedFilter: CatalogFilter = CatalogFilter.ALL,
    val selectedSort: CatalogSort = CatalogSort.FEATURED,
    val filteredEditions: List<ShoeEdition> = StudioCatalogRepository.editions,
    val inspectingShoe: ShoeEdition? = null,
    val showCustomBriefModal: Boolean = false,
    val lightboxIndex: Int? = null,
    val reservations: List<SlotReservation> = emptyList(),
    val latestConfirmation: SlotReservation? = null
)

class StudioViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(StudioUiState())
    val uiState: StateFlow<StudioUiState> = _uiState.asStateFlow()

    fun selectHeroAngle(angle: HeroAngle) {
        _uiState.update { it.copy(heroAngle = angle) }
    }

    fun toggleAutoOrbit() {
        _uiState.update { it.copy(autoOrbitEnabled = !it.autoOrbitEnabled) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { state ->
            val updated = state.copy(searchQuery = query)
            updated.copy(filteredEditions = computeFiltered(updated))
        }
    }

    fun selectFilter(filter: CatalogFilter) {
        _uiState.update { state ->
            val updated = state.copy(selectedFilter = filter)
            updated.copy(filteredEditions = computeFiltered(updated))
        }
    }

    fun selectSort(sort: CatalogSort) {
        _uiState.update { state ->
            val updated = state.copy(selectedSort = sort)
            updated.copy(filteredEditions = computeFiltered(updated))
        }
    }

    fun resetFilters() {
        _uiState.update { state ->
            val updated = state.copy(
                searchQuery = "",
                selectedFilter = CatalogFilter.ALL,
                selectedSort = CatalogSort.FEATURED
            )
            updated.copy(filteredEditions = computeFiltered(updated))
        }
    }

    fun openShoeInspector(shoe: ShoeEdition) {
        _uiState.update { it.copy(inspectingShoe = shoe) }
    }

    fun closeShoeInspector() {
        _uiState.update { it.copy(inspectingShoe = null) }
    }

    fun openCustomBrief() {
        _uiState.update { it.copy(showCustomBriefModal = true) }
    }

    fun closeCustomBrief() {
        _uiState.update { it.copy(showCustomBriefModal = false) }
    }

    fun openLightbox(index: Int) {
        _uiState.update { it.copy(lightboxIndex = index) }
    }

    fun closeLightbox() {
        _uiState.update { it.copy(lightboxIndex = null) }
    }

    fun stepLightbox(delta: Int) {
        val total = StudioCatalogRepository.lookbook.size
        _uiState.update { state ->
            val current = state.lightboxIndex ?: return@update state
            val next = ((current + delta) % total + total) % total
            state.copy(lightboxIndex = next)
        }
    }

    fun dismissLatestConfirmation() {
        _uiState.update { it.copy(latestConfirmation = null) }
    }

    fun submitReservation(
        shoe: ShoeEdition?,
        collectorName: String,
        shoeSize: String,
        sealFinish: String,
        heelInitials: String,
        email: String,
        notes: String
    ) {
        val cleanInitials = heelInitials.trim().uppercase().take(3)
        val hasInitials = cleanInitials.isNotEmpty()
        val totalUsd = shoe?.let { it.priceUsd + if (hasInitials) 25 else 0 }
        val subject = shoe?.let { "${it.title} (${it.id})" } ?: "Custom 1-of-1 Commission Brief"
        val refCode = "CT-REQ-${Random.nextInt(1000, 9999)}"
        val reservation = SlotReservation(
            refCode = refCode,
            collectorName = collectorName.trim(),
            subject = subject,
            shoeSize = shoeSize,
            sealFinish = sealFinish.substringBefore(" ("),
            heelInitials = cleanInitials,
            email = email.trim(),
            notes = notes.trim(),
            totalUsd = totalUsd,
            createdLabel = "Studio confirmation & 3-angle proof queued"
        )
        _uiState.update { state ->
            state.copy(
                inspectingShoe = null,
                showCustomBriefModal = false,
                reservations = listOf(reservation) + state.reservations,
                latestConfirmation = reservation
            )
        }
    }

    private fun computeFiltered(state: StudioUiState): List<ShoeEdition> {
        val query = state.searchQuery.trim().lowercase()
        val filtered = StudioCatalogRepository.editions.filter { shoe ->
            val matchesChip = when (state.selectedFilter) {
                CatalogFilter.ALL -> true
                CatalogFilter.HIGH_TOP -> shoe.silhouette == ShoeSilhouette.HIGH_TOP
                CatalogFilter.LOW_TOP -> shoe.silhouette == ShoeSilhouette.LOW_TOP
                CatalogFilter.CANVAS -> shoe.silhouette == ShoeSilhouette.CANVAS
                CatalogFilter.OPEN -> !shoe.isWaitlist
            }
            val matchesQuery = query.isEmpty() || listOf(
                shoe.id,
                shoe.title,
                shoe.artistLine,
                shoe.colorway,
                shoe.materials,
                shoe.description,
                shoe.tags.joinToString(" ")
            ).any { it.lowercase().contains(query) }
            matchesChip && matchesQuery
        }

        return when (state.selectedSort) {
            CatalogSort.FEATURED -> filtered.sortedBy { it.order }
            CatalogSort.PRICE_ASC -> filtered.sortedBy { it.priceUsd }
            CatalogSort.PRICE_DESC -> filtered.sortedByDescending { it.priceUsd }
            CatalogSort.SCARCITY -> filtered.sortedBy { it.remainingCount }
        }
    }
}
