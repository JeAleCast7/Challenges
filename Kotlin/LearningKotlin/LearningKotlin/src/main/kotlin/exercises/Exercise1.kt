package org.example.exercises

/**
Calculadora:
Crea una calculadora que reciba los siguientes parámetros.
- Nombre del producto
- Precio por unidad
- Cantidad
- % Descuento
- % Impuestos

El programa debe calcular. Ej 100.
- Subtotal (100)
- Cantidad descontada (10)
- Precio total después del descuento (90)
- Cantidad de impuestos  (9)
- Total
 */

import java.util.Scanner

val s = Scanner(System.`in`)

const val PRODUCT = "Apple"
const val UNIT_PRICE = 1000
const val DISCOUNT = 0.20
const val TAX = 0.10
const val MIN_AMOUNT_FOR_DIS = 2

fun main(){

    println("======= Bienvenido colega =======")
    println("Producto disponible:")
    println("$PRODUCT, $UNIT_PRICE por unidad")
    println("A compra de mas de 2 se aplica un descuento del 10% \n")
    println("Cuantas $PRODUCT vas a llevar? ")
    val amount = s.nextInt()
    println("\n")

    val subtotal = amount * UNIT_PRICE
    val discount =
        if (amount >= MIN_AMOUNT_FOR_DIS) {
            subtotal * DISCOUNT
        }
        else {
            0.0
        }
    val afterDiscount = subtotal - discount
    val taxes = afterDiscount * TAX
    val total = afterDiscount + taxes

    println("Subtotal:        $ $subtotal")
    println("Discount:        $ $discount")
    println("Total discount:  $ $afterDiscount")
    println("With tax:        $ $taxes")
    println("TOTAL:           $ $total")
}