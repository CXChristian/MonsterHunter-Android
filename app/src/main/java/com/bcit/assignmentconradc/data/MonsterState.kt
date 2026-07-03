package com.bcit.assignmentconradc.data

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import com.bcit.assignmentconradc.R

class MonsterState(private val monsterRepository: MonsterRepository) {
    val monsterList = mutableStateListOf<Monster>()

    val MonsterImageList = listOf(
        MonsterImage(R.drawable.aptonoth, 1),
        MonsterImage(R.drawable.jagras, 2),
        MonsterImage(R.drawable.mosswine, 5),
        MonsterImage(R.drawable.kelbi_icon2, 10),
        MonsterImage(R.drawable.greatjagras, 17),
        MonsterImage(R.drawable.kulu_ya_ku_icon, 18),
        MonsterImage(R.drawable.barroth, 20),
        MonsterImage(R.drawable.jyuratodus, 21),
        MonsterImage(R.drawable.tobi_kadachi_icon, 22),
        MonsterImage(R.drawable.anjanath, 23),
        MonsterImage(R.drawable.bazelgeuse, 25),
        MonsterImage(R.drawable.behemoth, 26),
        MonsterImage(R.drawable.deviljho, 27),
        MonsterImage(R.drawable.diablos_icon, 28),
        MonsterImage(R.drawable.black_diablos, 29),
        MonsterImage(R.drawable.dodogama, 30),
        MonsterImage(R.drawable.kirin_icon, 32),
        MonsterImage(R.drawable.lavasioth_icon, 35),
        MonsterImage(R.drawable.legiana, 36),
        MonsterImage(R.drawable.lunastra, 37),
        MonsterImage(R.drawable.nergigante_icon, 38),
        MonsterImage(R.drawable.rathalos_icon, 42),
        MonsterImage(R.drawable.rathian_icon, 43),
        MonsterImage(R.drawable.teostra_icon, 45),
        MonsterImage(R.drawable.vaal_hazak, 50),
        MonsterImage(R.drawable.xenojiiva, 51),
        MonsterImage(R.drawable.safijiiva, 55),
        MonsterImage(R.drawable.rajang, 57),
        MonsterImage(R.drawable.zinogre, 60),
    )

    suspend fun getMonster(){
        monsterList.also{
            it.clear()
            // Get list of monsters
            val monsters = monsterRepository.getMonster()

            // Update the monsters with images
            val updatedMonsters = updateMonsterImages(monsters, MonsterImageList)
            it.addAll(updatedMonsters)
        }
    }

    private fun updateMonsterImages(
        monsters: List<Monster>,
        monsterImages: List<MonsterImage>
    ): List<Monster> {
        // Find match monster image id with monster api id, add img else add null img
        // returns a list of new monsters of updated imgs
        return monsters.map { monster ->
            Log.v("monster id", monster.id.toString())
            monsterImages.find { it.id == monster.id }?.let {
                monsterImage -> monster.copy(image = monsterImage.image)
            } ?: monster.copy(image = R.drawable.nullmonsterimg)
        }
    }

}