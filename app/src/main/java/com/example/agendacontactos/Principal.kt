package com.example.agendacontactos

fun main(){
    val agenda = Agenda();

    do{
        println("-------------------");
        println("**** MENÚ DE AGENDA ****");
        println("1. Agregar un nuevo contacto");
        println("2. Mostrar contactos existentes");
        println("3. Buscar contacto");
        println("4. Salir");
        print("Elige una opción:");
        var opcion = readln();

        when (opcion){
            "1" -> {
                print("Nombre: ");
                val nombre = readln()?.trim().orEmpty();
                print("Telefono: ");
                val telefono = readln()?.trim().orEmpty();
                agenda.agregarContacto(nombre, telefono);
            }
            "2" -> {
                agenda.mostrarTodosLosContactos();
            }
            "3" -> {
                println("Ingresa el nombre del contacto");
                val con = readln().trim().orEmpty();
                val coin = agenda.buscarContacto(con)
                println(coin);
            }
            "4" -> {
                println("Proceso Finalizado")
            }
            else -> print("Opción no valida");
        }
    } while (opcion != "4");
}