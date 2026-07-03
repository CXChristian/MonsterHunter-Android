package com.bcit.assignmentconradc

import android.app.Application
import com.bcit.assignmentconradc.data.MonsterRepository
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.gson.gson


class MyApp : Application() {
    private val client = HttpClient{
        install(ContentNegotiation){
            gson()
        }
    }

val monsterRepository = MonsterRepository(client)
}