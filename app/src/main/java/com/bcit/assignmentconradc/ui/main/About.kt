package com.bcit.assignmentconradc.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun About(navController: NavController){
    Column(modifier = Modifier
        .background(Color(red = 230, green = 222, blue = 208))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Monster Hunter App", fontSize = 30.sp)
            Text("Created by: Conrad Christian", fontSize = 20.sp)
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("This was a really fun project. I was able to practice " +
                    "what I learned and make a proud deliverable involving API's. " +
                    "This was created as an assignment for COMP 3717... " +
                    "And I just love monster hunter.", fontSize = 20.sp)
        }
    }
}