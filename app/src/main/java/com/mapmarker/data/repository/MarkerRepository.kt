package com.mapmarker.data.repository

import com.mapmarker.data.local.MarkerDao
import com.mapmarker.data.model.MarkerEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MarkerRepository @Inject constructor(
    private val markerDao: MarkerDao
) {
    fun getAllMarkers(): Flow<List<MarkerEntity>> = markerDao.getAllMarkers()

    suspend fun addMarker(latitude: Double, longitude: Double, title: String): Long {
        val marker = MarkerEntity(
            latitude = latitude,
            longitude = longitude,
            title = title
        )
        return markerDao.insertMarker(marker)
    }

    suspend fun deleteMarker(markerId: Long) {
        markerDao.deleteMarkerById(markerId)
    }
}
