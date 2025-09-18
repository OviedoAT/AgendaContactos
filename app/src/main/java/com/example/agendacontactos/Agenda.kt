package com.example.agendacontactos

import android.R

class Agenda {
    private val contactos = mutableListOf<Contacto>();

    fun agregarContacto(nombre:String, telefono: String){
        val contactoNuevo = Contacto(nombre, telefono);
        contactos.add(contactoNuevo);
    }

    fun mostrarTodosLosContactos(){
        if (contactos.isEmpty()){
            println("La agenda no almacena ningún contacto");
        }
        else{
            println("Los contactos almacenados son:")
            for ((indice, cont) in contactos.withIndex()) {
                println("${indice+1}. ${cont.nombre} - Telefono: ${cont.telefono}.");
            }
        }
    }

    fun buscarContacto(nombre: String){
        val contacto = contactos.find{it.nombre.contains(nombre, ignoreCase=true)};

        if (contacto != null){
            println("Resultado encontrado: ${contacto.nombre} - ${contacto.telefono}.");
        }
        else{
            println("No se encontraron resultados en la busqueda.");
        }
    }
}