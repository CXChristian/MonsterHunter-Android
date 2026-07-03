package com.bcit.assignmentconradc

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.bcit.assignmentconradc.data.MonsterState
import com.bcit.assignmentconradc.ui.main.MainPage
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bcit.assignmentconradc.routes.Screen
import com.bcit.assignmentconradc.ui.MHNavBar
import com.bcit.assignmentconradc.ui.MHTopNavBar
import com.bcit.assignmentconradc.ui.main.MonsterDetails
import com.bcit.assignmentconradc.ui.main.About


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val monsterRepository = (application as MyApp).monsterRepository  // store monster repo as val
        val monsterState = MonsterState(monsterRepository)  // reference monster state

        setContent {
            MonsterHunterApp(monsterState)
        }
    }

    @Composable
    fun MonsterHunterApp(monsterState: MonsterState){
        val loadingAPI = remember { mutableStateOf(true) }

        // Composable and Coroutine
        LaunchedEffect(monsterState){
            monsterState.getMonster()  // calls api and store monsters in monster state
            loadingAPI.value = false
        }

        // Loading page display if loadingAPI is not finished
        if (loadingAPI.value){
            LoadingContent()
        } else {
            MainContent(monsterState)
        }
    }

    @Composable
    fun LoadingContent(){
        Row(horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
            .fillMaxSize()
            .background(color = Color(red = 206, green = 191, blue = 163))
        ){
            Text("Monster Hunter App is Loading...")
        }
    }

    @Composable
    fun MainContent(monsterState: MonsterState){
        val navController = rememberNavController()

        Scaffold (
            bottomBar = {
                MHNavBar(navController = navController)
            },
            topBar = {
                MHTopNavBar(navController = navController)
            }
        ){ paddingValues: PaddingValues ->
            NavHost(
                navController = navController,
                startDestination = Screen.MainPage.route,
                modifier = Modifier.padding(paddingValues)
            ){
                composable(Screen.MainPage.route) {
                    MainPage(monsterState, navController)
                }

                composable(Screen.MonsterDetails.route) {
                    val id = it.arguments?.getString("id")
                    if (id != null) {
                        Log.v("passing into details: id", id)
                        MonsterDetails(monsterState, id.toInt()-1, navController)
                    }
                }

                composable(Screen.About.route) {
                    About(navController)
                }
            }
        }
    }
}
