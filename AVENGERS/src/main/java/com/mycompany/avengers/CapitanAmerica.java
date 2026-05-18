/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.avengers;

public class CapitanAmerica extends Avenger {

    public CapitanAmerica() {
        super("Capitan America");
    }

    @Override
    public void pelearContraThanos() {
        System.out.println(nombre +
        " pelea usando el escudo y el martillo Mjolnir.");
    }
}