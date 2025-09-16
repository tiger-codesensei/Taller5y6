/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taller5.ejercicio3;

class Persona {
    // Atributo privado, solo accesible dentro de esta clase
    private String nombre;

    // Atributo con acceso de paquete (default)
    int edad;

    // Métodos públicos para interactuar con el atributo privado
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}