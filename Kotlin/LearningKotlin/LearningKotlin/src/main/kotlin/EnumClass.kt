package org.example

fun main(){
    val computer = Item(ItemCategory.TECHNOLOGY)
    val ps5 = Item(ItemCategory.TECHNOLOGY)

    when (ps5.category){
        ItemCategory.TECHNOLOGY -> println("")
        ItemCategory.HOME -> println("")
        ItemCategory.FOOD -> println("")
        ItemCategory.SPORT -> println("")
    }
}

data class Item(val category:ItemCategory)

//ENUM NO TIENE () SOLO LLEVA {}
enum class ItemCategory{
    TECHNOLOGY,
    HOME,
    FOOD,
    SPORT
}