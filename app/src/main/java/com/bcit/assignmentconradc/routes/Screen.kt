package com.bcit.assignmentconradc.routes

enum class Screen(val route:String){
    MainPage("MainPage"),
    About("about"),
    MonsterDetails("details/{id}")
}