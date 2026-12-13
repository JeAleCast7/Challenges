package org.example

fun main(){
    val product1 = "Raton"
    val product2 = "Pantalla"
    val product3 = "Teclado"

    //En lugar de eso:

    //val products:List<String> = listOf("Raton", "Pantalla", "Teclado")
    // Las listas mutables permiten agregar nuevos elementos a la lista (.add) sin explicitamente acceder a ella
    val products:MutableList<String> = mutableListOf("Raton", "Pantalla", "Teclado")

    println(products)
    println(products.first())
    println(products.last())
    println(products.size)

    products.add("Webcam")
    products.add(0, "Portatil")
    products.remove("Raton")
    products.removeAt(1)
    println(products)



    forLists()
}

fun forLists(){
    val products:MutableList<String> = mutableListOf("Raton", "Pantalla", "Teclado")
    val emptyList = mutableListOf<String>()

    for (product in products){
        println("El producto es $product")
    }

    products.forEach{ IT -> println(IT)}

    for (index in products.indices){
        println("Para la posicion $index el producto es ${products[index]}")
    }

    for ((index, product) in products.withIndex()){
         println("Para la posicion $index el producto es $product")
    }

    if ("Raton" in products){
        println("El producto si existe")
    }else {
        println("El producto no existe")
    }

    if (emptyList.isEmpty()){
        println("List is empty")
    }


}