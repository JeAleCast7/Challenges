package org.example

fun main() {

    val userRole = "admin"

    val permission =
        if (userRole == "admin"){
            "Full access"
        }else if (userRole == "viewer"){
            "Viewer access"
        }else if (userRole == "editor"){
            "Editor access"
        }else {
            "Unknown role"
        }
    // EN LUGAR DE ESO HACEMOS LO SIGUIENTE:

    val permission2 = when(userRole){
        "admin"->"Full access"
        "viewer"->"Viewer access"
        "editor"->"Editor access"
        else->"Unknown role"
    }


}