package com.mapmarker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.maps.model.LatLng
import com.mapmarker.data.model.MarkerEntity
import com.mapmarker.data.repository.MarkerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MapUiState(
    val markers: List<MarkerEntity> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class MarkerViewModel @Inject constructor(
    private val repository: MarkerRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MapUiState(isLoading = true))
    val uiState: StateFlow<MapUiState> = _uiState.asStateFlow()

    init {
        loadMarkers()
    }

    private fun loadMarkers() {
        viewModelScope.launch {
            repository.getAllMarkers()
                .catch { e ->
                    _uiState.update { it.copy(isLoading = false, errorMessage = e.message) }
                }
                .collect { markers ->
                    _uiState.update {
                        it.copy(markers = markers, isLoading = false, errorMessage = null)
                    }
                }
        }
    }

    fun addMarker(latLng: LatLng) {
        viewModelScope.launch {
//            val index = _uiState.value.markers.size + 1
            repository.addMarker(
                latitude = latLng.latitude,
                longitude = latLng.longitude,
                title = "Marker"
            )
        }
    }

    fun deleteMarker(markerId: Long) {
        viewModelScope.launch {
            repository.deleteMarker(markerId)
        }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}
