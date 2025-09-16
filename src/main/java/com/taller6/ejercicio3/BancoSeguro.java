/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taller6.ejercicio3;

public class BancoSeguro {
    // El saldo es privado para que solo la clase BancoSeguro pueda acceder a él
    private double saldo;

    // El constructor inicializa el saldo
    public BancoSeguro(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    // Método para depositar dinero (con validación)
    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito exitoso. Nuevo saldo: " + this.saldo);
        } else {
            System.out.println("El monto a depositar debe ser mayor que cero.");
        }
    }

    // Método para retirar dinero (con validación)
    public void retirar(double monto) {
        if (monto > 0 && monto <= this.saldo) {
            this.saldo -= monto;
            System.out.println("Retiro exitoso. Nuevo saldo: " + this.saldo);
        } else {
            System.out.println("Saldo insuficiente o monto inválido.");
        }
    }

    // Método para obtener el saldo
    public double getSaldo() {
        return this.saldo;
    }
}