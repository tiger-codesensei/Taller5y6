/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taller6.ejercicio2.principal;

import com.taller6.ejercicio2.vehiculos.Vehiculo;

public class Main {
    public static void main(String[] args) {
        Vehiculo vehiculo = new Vehiculo();
        
        // Este código generará un error de compilación.
        // El atributo 'tipo' es protected y no es visible en este paquete
        // ya que 'Main' no es una subclase de 'Vehiculo'.
        System.out.println(vehiculo.tipo);
    }
}