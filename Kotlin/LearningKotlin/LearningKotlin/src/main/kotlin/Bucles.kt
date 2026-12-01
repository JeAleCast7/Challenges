package org.example

fun main() {
    for (i in 1..10) {
        //println("Que pasa larva $i")
    }

    //KOTLIN TIENE STEPS (va de 2 en 2)
    val firstLesson =2
    val lastLesson = 10

    for (i in firstLesson..lastLesson step 2){
        //println("Que pasa oruga $i")
    }

    var batteryLevel = 100

    //WHILE NO EJECTURA HASTA COMPROBAR QUE LA CONDICION ES true
    while(batteryLevel > 0){
        //println(batteryLevel)
        batteryLevel -= 25
    }

    //DO EJECUTA AL MENOS UNA VEZ AUN ASI LA CONDICION DE WHILE SEA false
    do {
        println(batteryLevel)
        batteryLevel -= 25
    }while (batteryLevel > 100)
}