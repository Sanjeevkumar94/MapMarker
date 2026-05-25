package com.mapmarker.di

import android.content.Context
import androidx.room.Room
import com.mapmarker.data.local.MarkerDao
import com.mapmarker.data.local.MarkerDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideMarkerDatabase(@ApplicationContext context: Context): MarkerDatabase {
        return Room.databaseBuilder(
            context,
            MarkerDatabase::class.java,
            "marker_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideMarkerDao(database: MarkerDatabase): MarkerDao {
        return database.markerDao()
    }
}
