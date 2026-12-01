package org.example

fun main() {

    val level = 8
    when {
        level > 0 && level <= 3 -> print("Noob")
        level > 3 && level <= 5 -> print("Beginner")
        level > 5 && level <= 7 -> print("Pro")
        level > 7 -> print("CRACK")
        else -> ""
    }

    //EN LUGAR DE ESTO HACEMOS ESTO:
    when (level) {
        in 0..3 -> print("Noob")
        in 4..5 -> print("Beginner")
        in 6..7 -> print("Pro")
        in 7..8 -> print("CRACK")
        else -> print("Unknown")
    }
}