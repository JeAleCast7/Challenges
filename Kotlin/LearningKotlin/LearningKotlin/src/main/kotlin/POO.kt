package org.example

fun main(){
    val productName:String = "Keyboard"
    val productPrice:Double = 29.99

    val productName2:String = "Mouse"
    val productPrice2:Double = 19.99

    //En lugar de eso:
    //======================================

    //Constructor, creamos el objeto con sus carecteristicas basandonos en la plantilla
    val keyboard: Product = Product("Keyboard", 29.99, 765)
    val mouse = Product("Mouse", 19.99, 23)

    println(mouse.productName)

    //Con esto cada producto muestra su informacion
    keyboard.showInformation()
    mouse.showInformation()

    //Para aplicar un descuento
    keyboard.applyDiscount(50)
    keyboard.showInformation()
}

//Plantilla del objeto
class Product(
    val productName: String,
    var productPrice: Double,
    val productStock: Int
){
    fun showInformation(){
        println("El nombre del producto es: $productName y su precio es: $productPrice")
    }

    fun applyDiscount(discount: Int){
        val discountAmount = productPrice * discount/100
        productPrice = productPrice - discountAmount
        // productPrice -= discountAmount

    }
}