package ru.utilityorders.mobile.data.sources.local

import androidx.datastore.core.DataStore
import ru.utilityorders.mobile.data.entities.SettingsData
import ru.utilityorders.mobile.data.sources.JwtStorageLocalSource

class JwtStorageLocalSourceImpl(private val client: DataStore<SettingsData>): JwtStorageLocalSource {

    override fun fetchProperty() = client.data

    override suspend fun addProperty(value: SettingsData) =
        client.updateData {
            it.copy(value.accessToken, value.refreshToken)
        }
}