 package com.mycompany.controlestudiantes;
//Importamos las tools necesarias
//Scanner para capturar los datos ingresados
import java.util.Scanner;
//ArrayList para manejar Listas de Arreglos
import java.util.ArrayList;


public class ControlEstudiantes {

//Instanciamos la lista de arreglos como "estudiantes"
static ArrayList<String[]> estudiantes = new ArrayList<>();
static Scanner sc = new Scanner(System.in);
//Definimos como tipo de dato Integer "opc" lo cual es para los switch case
static int opc;

//CONSTANTES
static final int SEMESTRE_MIN = 1;
static final int SEMESTRE_MAX = 10;
static final String[] FACULTADES = {"Medicina", 
                                    "Ingenieria",
                                    "Administracion",
                                    "Ciencias"};

static final String[][] PROGRAMAS = {
    {"Enfermeria", "Odontologia", "Cirugia"},
    {"Ingenieria de Software", "Ingenieria en Sonido", "Ingenieria en ciberseguridad"},
    {"Administracion de empresas"},
    {"Matematicas", "Quimica"}
    };


    public static void main(String[] args) {
        //Se llama a la funcion menu para ser desplegada como argumento principal del programa
        menu();
    }
    
    public static void menu(){
        System.out.println("======================================");
        System.out.println("======= CONTROL DE ESTUDIANTES =======");
        System.out.println("======================================");
        System.out.println("1. Agregar usuario");
        System.out.println("2. Consultar usuario");
        //System.out.println("3. Modificar usuario");
        //System.out.println("4. Eliminar usuario");
        //System.out.println("5. Modificar facultad");
        //System.out.println("6. Programas");
        System.out.println("3. Salir");
        opc = sc.nextInt();
        
        switch (opc) {
            case 1:
                //Se llama a la funcion
                agregarEstudiante();
                break;
                
            case 2:
                //Se llama a la funcion
                consultarEstudiante();
                break;
                
            case 3:
                break;
                
            default:
                System.out.println("Valor digitado invalido...");;
        }
    }
    public static void agregarEstudiante(){
        //Definimos los parametros que debe llevar un Estudiante
        String[] parametro = new String[6];
            
        System.out.println("Nombres: ");
        parametro[0] = sc.next();
        
        System.out.println("Apellidos: ");
        parametro[1] = sc.next();
        
        System.out.println("Documento: ");
        parametro[2] = sc.next();
        
        System.out.println("Facultad: ");
        parametro[3] = sc.next();
        
        System.out.println("Programa: ");
        parametro[4] = sc.next();
        
        System.out.println("Semestre: ");
        parametro[5] = sc.next();
        
        estudiantes.add(parametro);
        System.out.println("Estudiante agregado correctamente...");
        
        menu();
    }
    public static void consultarEstudiante(){
        System.out.println("======= CONSULTAR ESTUDIANTE ========");
        System.out.println("1. Consulta por documento: ");
        System.out.println("2. Consultar por facultad: ");
        System.out.println("3. Salir (Menu)");
        opc = sc.nextInt();
        
        switch (opc) {
            case 1:
                consultarDocumento();
                break;
            
            case 2:
                consultarFacultad();
                
            case 3:
                menu();
                
            default:
                System.out.println("Valor ingresado no valido...");;
        }
    }
    public static void consultarDocumento(){
        
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registados");
            menu();
            return;
        }
        
        System.out.println("======= Consultar Estudiantes ========");
        System.out.println("Documento: ");
        String buscado = sc.next();
        
        boolean encontrado = false;
        for (String[] e : estudiantes) {
            if (e[2].equals(buscado)) {
                System.out.println("====== Documento corresponde =======");
                System.out.println("Nombres: " + e[0]);
                System.out.println("Apellidos: " + e[1]);
                System.out.println("Documento: " + e[2]);
                System.out.println("Facultad: " + e[3]);
                System.out.println("Facultad: " + e[4]);
                System.out.println("Semestre: " + e[5]);
                encontrado = true;
                consultarEstudiante();
            }
        }
    
    if (!encontrado) {
        System.out.println("No existe ese estudiante");}
    }
    
    public static void consultarFacultad(){
        
        if (estudiantes.isEmpty()){
            System.out.println("No hay estudiantes registrados");
            menu();
            return;
        }
        
        System.out.println("======= Consultar por Facultad ========");
        System.out.println("Facultades: ");
        for (int i = 0; i < FACULTADES.length; i++) {
            System.out.println(FACULTADES[i]);
        }
        
        boolean encontrado = false;
        
        for (int i = 0; i < 10; i++) {
            
        }
    }
}