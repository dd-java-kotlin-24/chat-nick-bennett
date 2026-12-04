package edu.cnm.deepdive.chat.client.service.conversion

import com.squareup.moshi.FromJson
import com.squareup.moshi.ToJson
import jakarta.inject.Singleton
import java.time.Instant
import javax.inject.Inject

@Singleton
class InstantStringConverter @Inject constructor() {
    @ToJson
    fun instantToString(value: Instant?): String? =
        value?.toString()

    @FromJson
    fun stringToInstant(value: String?): Instant? =
        value?.let { Instant.parse(it) }
}