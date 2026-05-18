/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.avengers;

public class Ironman extends Avenger {

    public Ironman() {
        super("Iron Man");
    }

    @Override
    public void pelearContraThanos() {
        System.out.println(nombre +
        " usa el Nano Guantelete y las armaduras.");
    }
}