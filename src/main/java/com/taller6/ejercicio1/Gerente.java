/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taller6.ejercicio1;

public class Gerente extends Empleado {
    // Propiedad adicional para la clase Gerente
    private String departamento;

    public Gerente(String nombre, double salario, String departamento) {
        super(nombre, salario); // Llama al constructor de la clase padre
        this.departamento = departamento;
    }

    // Sobrescribe el método de la clase padre para mostrar información adicional
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion(); // Llama al método de la clase padre
        System.out.println("Departamento: " + this.departamento);
    }
}