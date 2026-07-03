package com.bcit.assignmentconradc.data

enum class ApiEndpoints(val url:String){
    BASE_URL("https://mhw-db.com"),
    MONSTERS("${BASE_URL.url}/monsters"),
    MONSTERS_ID("${MONSTERS.url}/id")

}
