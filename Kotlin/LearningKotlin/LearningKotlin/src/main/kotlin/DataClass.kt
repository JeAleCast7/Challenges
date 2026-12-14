package org.example

fun main(){
    val example1 = Example("Cast")
    val example2 = Example("Cast")
    val result: Boolean = example1 == example2
    println(result)

    /**
     * imprime false porque???? si tienen lo mismo!
     * cuando tenemos de plantilla una class normal, lo que va a comparar es el objeto como tal,
     * no sus caracteristicas, en este caso sus instancias, pero cuando se tiene un data class
     * lo que va a comparar son sus atributos no al objeto
     *
     */

    //Esto crea una copia de example 1 con todos sus atributos dentro de .copy() se puede modificar un atributo
    //a cualquier necesidad
    val example3 = example1.copy(name = "Luis")
    println(example3)
}
//class Example(val name:String)
data class Example(val name:String)