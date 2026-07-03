package com.bcit.assignmentconradc.data

data class MonsterImage(val image: Int, val id: Int)

data class Monster(
    val id: Int,
    val type: String,
    val species: String,
    val name: String,
    val description: String,
    val elements: List<String>,
    val image: Int
)