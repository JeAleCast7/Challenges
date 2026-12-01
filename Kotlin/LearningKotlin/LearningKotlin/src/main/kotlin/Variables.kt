package org.example

fun main() {
    //val es inmutable
    //var es mutable

    //NUMERICAS
    var num = 1 //Infiere que es tipo Int
    var num2:Int = 2 //Especifico que es tipo Int
    var num3:Long = 312412342342234 //Numeros largos
    var num4:Float = 3.1416F //Especifico al final con una F
    var num5:Double = 4.54324235 //Double es mas preciso que Float

    //ALFANUMERICAS
    var name:String = "CHAD" //Para cadenas de texto
    var miniExample:Char = 'A' // Para carateres (Solo soporta uno)

    //BOOLEANAS
    val age = 30
    var isPremium:Boolean = true
    val isThirty:Boolean = age == 30
    val isNotThirty:Boolean = age != 30
    val isAdult:Boolean = age >= 30

    //OPERADORES LOGICOS
    /**
     * && (AND: Ambas opciones tienen que ser true)
     * || (OR: Una de las opciones tiene que ser true)
     * ! (Invertir el valor)
     */

    val nombre = "Cast"
    val ageCast = 20

    println("Me llamo $nombre y tengo $ageCast years")

}