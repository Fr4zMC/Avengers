/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.avengers;
public class Avenger {

    protected String nombre;

    public Avenger(String nombre) {
        this.nombre = nombre;
    }

    // Método general
    public void pelearContraThanos() {
        System.out.println(nombre + " pelea contra Thanos.");
    }
}