package org.example.exercises

/**
 * Ejercicio: organiza una calculadora de productos usando funciones
 *
 * Crea un programa que calcule el precio final de un producto.
 *
 * Datos del producto:
 * - Nombre del producto: "Curso de Kotlin"
 * - Precio por unidad: 99.0
 * - Cantidad: 2
 * - Porcentaje de descuento: 10.0
 * - Porcentaje de impuestos: 7.0
 *
 * El programa debe calcular:
 * - Subtotal
 * - Cantidad descontada
 * - Precio después del descuento
 * - Cantidad de impuestos
 * - Precio final
 *
 * Requisitos:
 * - Crea funciones sin parámetros para mostrar los mensajes de bienvenida y despedida.
 * - Crea funciones con parámetros de entrada para mostrar la información del producto y el resumen final.
 * - Crea funciones con valor de retorno para calcular las diferentes cantidades.
 * - Llama a todo desde main.
 **/

const val COST:Double = 99.0
const val IMPUESTO:Double = 0.07
const val DESCUENTO:Double = 0.10
const val STOCK = 2

fun main(){
    bienvenida()
    productoInformacion("Kotlin", COST,  STOCK)
    val userInput = seleccion(STOCK)
}

fun bienvenida(){
    println("================================================")
    println("Bienvenid@, estos son los productos disponibles:")
    println("================================================")
}

fun productoInformacion(name:String, price: Double, quantity: Int) {
    println("Curso de: $name")
    println("Precio por unidad: $price")
    println("Cantidad: $quantity")
    println("Porcentaje de descuento: ${DESCUENTO * 100} %")
    println("Porcentaje de impuesto: ${IMPUESTO * 100} %")
}

fun seleccion(maxQuantity: Int) {
    println("==============")
    println("Digite la cantidad: ")
    while (true) {
        val input = readln().toInt()

        if (input !in 1..2) {
            println("La cantidad maxima es: $maxQuantity")
        }
        else {
            calculo(userInput = input)
            break
        }
    }
}

fun calculo(userInput: Int){
    val subtotal = COST * userInput
    val discount = DESCUENTO * subtotal
    val afterDiscount = subtotal - discount
    val taxes = afterDiscount * IMPUESTO
    val total = afterDiscount + taxes

    println("Subtotal:        $ $subtotal")
    println("Discount:        $ $discount")
    println("Total discount:  $ $afterDiscount")
    println("With tax:        $ $taxes")
    println("TOTAL:           $ $total")
}
