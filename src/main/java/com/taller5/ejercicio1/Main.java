/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taller5.ejercicio1;

/**
 *
 * @author VP
 */
public class Main {
    public static void main(String[] args) {
        // 1. Crear una instancia de la clase Producto.
        // Se puede acceder a la clase Producto y a su constructor porque están en el mismo paquete.
        Producto producto1 = new Producto("Laptop", 1200.50, 5);
        
        // 2. Llamar al método mostrarInfo() para imprimir los detalles.
        // El método mostrarInfo() es accesible porque tiene acceso de paquete.
        producto1.mostrarInfo();
        
        // 3. Acceder a los atributos directamente para demostrar el acceso de paquete.
        System.out.println("Nombre del producto: " + producto1.nombre);
    }
}