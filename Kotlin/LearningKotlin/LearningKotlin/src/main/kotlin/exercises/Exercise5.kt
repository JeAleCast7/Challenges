package org.example.exercises

/**
Agenda de contactos:
Crea un programa que permita gestionar una agenda mediante un menú.

La agenda debe comenzar con estos contactos:
- Ana
- Carlos
- Lucía

El programa debe mostrar continuamente estas opciones:

1. Mostrar agenda
2. Añadir contacto
3. Eliminar contacto
4. Salir

Funcionamiento:
- Si el usuario selecciona 1, se debe mostrar la agenda completa.
- Si selecciona 2, se debe pedir el nombre de un contacto y añadirlo.
- Si selecciona 3, se debe pedir el nombre de un contacto y eliminarlo.
- Si el contacto no existe, se debe mostrar "Contacto no encontrado".
- Si selecciona 4, el programa debe finalizar.
- Si introduce otra opción, se debe mostrar "Opción no válida".

Ejemplo:

1. Mostrar agenda
2. Añadir contacto
3. Eliminar contacto
4. Salir

Selecciona una opción:
2

Escribe el nombre del contacto:
Pedro

Contacto añadido correctamente.

Conceptos que debes utilizar:
- MutableList
- mutableListOf()
- add()
- remove()
- while
- when
- if
- readln()
- toInt()
 */
val contactsList:MutableList<String> = mutableListOf("Ana", "Carlos", "Lucia")

fun main(){
    menu()
}

fun menu(){

    while (true) {
        println("=======================")
        println("Bienvenid@, a la agenda")
        println("=======================")
        println(
                    "1. Mostrar agenda\n" +
                    "2. Añadir contacto\n" +
                    "3. Eliminar contacto\n" +
                    "4. Salir"
        )
        val input = readln().toInt()

        when (input) {
            1 -> printContacts()
            2 -> addContact()
            3 -> deleteContact()
            4 -> break
            else -> println("Digite algo valido")
        }
    }
}

fun printContacts(){
    contactsList.forEach {IT -> println(IT)}
}

fun addContact(){
    println("=======================")
    println("Vas a agregar contacto ")
    println("Escribe el contacto:   ")
    val addContactInput = readln()
    contactsList.add("$addContactInput")
    println("Agregaste: ${contactsList.last()} \n")
}

fun deleteContact(){
    println("=======================")
    println("Vas a eliminar contacto")
    println("Escribe el contacto:   ")
    val removeContactInput = readln()

    if (removeContactInput.isEmpty() || removeContactInput !in contactsList){
        println("Contacto ingresado no existe \n")
    }
    else{
        contactsList.remove("$removeContactInput")
        println("Eliminaste a $removeContactInput \n")
    }

}
