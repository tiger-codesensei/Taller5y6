/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taller6.ejercicio1;

public class Empleado {
    // Propiedades con acceso protegido para que las subclases puedan acceder a ellas
    protected String nombre;
    protected double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }
    
    // Método que se sobrescribirá en la clase hija
    public void mostrarInformacion() {
        System.out.println("Nombre: " + this.nombre + ", Salario: $" + this.salario);
    }
}