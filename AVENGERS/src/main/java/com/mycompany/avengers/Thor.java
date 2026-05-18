/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.avengers;

public class Thor extends Avenger {

    public Thor() {
        super("Thor");
    }

    @Override
    public void pelearContraThanos() {
        System.out.println(nombre +
        " invoca rayos con Stormbreaker.");
    }
}