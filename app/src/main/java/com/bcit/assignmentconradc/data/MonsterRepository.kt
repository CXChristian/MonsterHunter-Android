package com.bcit.assignmentconradc.data

import android.util.Log
import com.google.gson.Gson
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import com.google.gson.reflect.TypeToken
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class MonsterRepository(private val client: HttpClient) {
    suspend fun getMonster() : List<Monster> {
        val response = client.get(ApiEndpoints.MONSTERS.url)

        // The api is given as JsonArray, not JsonObject
        val json = response.body<JsonArray>().toString()
        Log.v("API Response: Monsters", json)

        return deserializeJson(json)
    }

    // Returns list of monster
    private fun deserializeJson(json:String): List<Monster>{
        // Identify the type of list that the deserializer creates
        val listType = object : TypeToken<List<Monster>>() {}.type
        // return deserialize json into List of Monster
        return Gson().fromJson(json, listType)
    }
}