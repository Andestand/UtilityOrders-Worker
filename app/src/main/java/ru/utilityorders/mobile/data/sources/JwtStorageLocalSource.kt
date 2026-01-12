package ru.utilityorders.mobile.data.sources

import kotlinx.coroutines.flow.Flow
import ru.utilityorders.mobile.data.entities.SettingsData

interface JwtStorageLocalSource {
    fun fetchProperty(): Flow<SettingsData>

    suspend fun addProperty(value: SettingsData): SettingsData
}