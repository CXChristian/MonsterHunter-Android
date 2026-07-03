package com.bcit.assignmentconradc.ui.main

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.bcit.assignmentconradc.data.MonsterState

@Composable
fun MainPage(monsterState: MonsterState, navController: NavController){
    LazyColumn(modifier = Modifier
        .fillMaxSize()
        .background(Color(red = 230, green = 222, blue = 208))
    ){
        // Monster Boxes
        items(monsterState.monsterList.size){
            val monsterID = monsterState.monsterList[it].id
            val monsterName = monsterState.monsterList[it].name
            val monsterSpecies = monsterState.monsterList[it].species
            val monsterType = monsterState.monsterList[it].type
            val monsterImg = monsterState.monsterList[it].image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .size(130.dp)
                    .padding(10.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(color = Color(red = 206, green = 191, blue = 163))
                    .clickable {
                        val id = monsterID.toString()
                        Log.v("box clicked, ID", id)
                        navController.navigate("details/$id")
                    }
            ){
                Row() {
                    Image(
                        painter = painterResource(monsterImg),
                        contentDescription = "Monster Icon",
                        modifier = Modifier
                            .size(width = 110.dp, height = 110.dp)

                    )
                    Column(verticalArrangement = Arrangement.SpaceEvenly){
                        Text(modifier = Modifier
                            .padding(top = 10.dp, start = 10.dp),
                            text = monsterName,
                            fontSize = 24.sp
                        )
                        Text(modifier = Modifier.padding(start = 10.dp, top = 5.dp, bottom = 5.dp),
                            text = "Monster Type: $monsterType"
                        )
                        Text(modifier = Modifier.padding(start = 10.dp, top = 5.dp, bottom = 5.dp),
                            text = "Monster Species: $monsterSpecies"
                        )
                    }
                }
            }
        }
    }
}


// Was going to try filter, no time
@Composable
fun FilterSpeciesMonster() {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text("Species")
        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ){
            Text("Herbivore")
            Text("Fanged Wyvern")
            Text("Wingdrake")
        }
    }
}

@Composable
fun FilterSizeMonster() {
    // Size
    Row(modifier = Modifier.fillMaxWidth()) {
        Text("Size:")
        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ){
            FilterColumnPopulate()
        }
    }
}

@Composable
fun FilterColumnPopulate(){

    Column {
        Text("Small")
    }
    Column(){
        Text("Large")
    }
    Column(){
        Text("Large")
    }
}