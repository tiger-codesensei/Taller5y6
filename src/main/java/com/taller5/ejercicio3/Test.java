/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taller5.ejercicio3;

public class Test {
    public static void main(String[] args) {
        Persona persona = new Persona();
        
        // Se puede acceder a 'edad' directamente porque es de paquete
        persona.edad = 30;

        // Esto generaría un error de compilación porque 'nombre' es privado
        // persona.nombre = "Juan"; 

        // Se accede a 'nombre' a través de los métodos públicos
        persona.setNombre("Juan");
        
        System.out.println("Nombre: " + persona.getNombre());
        System.out.println("Edad: " + persona.edad);
    }
}