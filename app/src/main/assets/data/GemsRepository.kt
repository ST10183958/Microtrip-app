package com.prog7313.sandbox.data

import android.content.Context
import com.prog7313.sandbox.model.Gem
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json

fun loadGemsFromAssets(context: Context): List<Gem> {
    val jsonString = context.assets.open("data/gems.json")
        .bufferedReader()
        .use { it.readText() }

    val json = Json { ignoreUnknownKeys = true }
    return json.decodeFromString(ListSerializer(Gem.serializer()), jsonString)
}