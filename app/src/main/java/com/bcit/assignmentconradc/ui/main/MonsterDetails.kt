package com.bcit.assignmentconradc.ui.main

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.bcit.assignmentconradc.data.MonsterState

@Composable
fun MonsterDetails(monsterState: MonsterState, id: Int, navController: NavController){
    val monsterID: Int

    // Monster Hunter API Skips Monster ID 46, 47. refer Log for api request call
    if (id > 46) {
        monsterID = id - 2
    } else {
        monsterID = id
    }

    val monster = monsterState.monsterList[monsterID]
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(red = 230, green = 222, blue = 208)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ){
        Box(modifier = Modifier
            .shadow(10.dp, shape = RoundedCornerShape(24.dp))
            .fillMaxSize(fraction = 0.92F)
            .background(color = Color(red = 206, green = 191, blue = 163)),
            contentAlignment = Alignment.Center
            ){
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Image
                Row(modifier = Modifier.size(200.dp)) {
                    Image(
                        painter = painterResource(monster.image),
                        contentDescription = "Monster Icon",
                        modifier = Modifier.size(200.dp)  // matches 200.dp
                    )
                }

                // Info
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(shape = RoundedCornerShape(24.dp))
                        .fillMaxSize(fraction = 0.92F)
                        .background(color = Color(red = 230, green = 222, blue = 208))
                ) {  // Monster Info
                    Text(monster.name, fontSize = 40.sp)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier
                            .shadow(7.dp, shape = RoundedCornerShape(15.dp))
                            .background(color = Color(red = 243, green = 239, blue = 233))
                            .fillMaxWidth(fraction = 0.92F)
                    ){
                        Text(monster.type, fontSize = 20.sp)
                        Text(monster.species, fontSize = 20.sp)
                        for (element in monster.elements) {
                            Text(element, fontSize = 20.sp)
                        }
                    }

                    Text(text = monster.description,
                        fontSize = 20.sp,
                        modifier = Modifier.padding(15.dp)

                    )
                }
            }
        }
    }
}