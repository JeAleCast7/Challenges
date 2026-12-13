package org.example

fun main() {
    //El signo ? significa que la variable puede ser nulleable, es decir que puede recibir
    //null y String de lo contrario siempre se quedaria null y no funcionaria
    val name: String? = null
    val surname: String = "Lopez"

    println(name)
    //println(name.length)
    println(surname.length)

    /*
    * OUTPUT
    * null
    * 5
    */

    if (name != null) {
        println(name.length)
    }else{
        println("name es null")
    }

    if (name == null){
        println("name es null")
    }

    //Safe call
    val myName:String? = "Dudeman"
    println(myName!!.length)
    println(myName!!)

    //Elvis Operator ?:
    val myName2:String? = null
    // Si myName2 es null reemplazalo con lo siguiente ?: "Larva"
    // En caso de que no sea null, quedate con eso y no pases a lo siguiente
    println(myName2 ?: "Larva")
}

//En esta funcion primero se comprueba el null antes de imprimir, de lo contrario el programa no compila
fun showName(name: String?){
    if (name == null){
        println("name es null")
        return
    }

    println("User: $name")
    println("Longitud: ${name.length}")


}