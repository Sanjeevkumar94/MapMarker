package com.mapmarker.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mapmarker.data.model.MarkerEntity

@Database(
    entities = [MarkerEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MarkerDatabase : RoomDatabase() {
    abstract fun markerDao(): MarkerDao
}
