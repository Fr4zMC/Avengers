/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.avengers;

public class Main {

    public static void main(String[] args) {

        // Polimorfismo
        Avenger avenger1 = new Ironman();
        Avenger avenger2 = new CapitanAmerica();
        Avenger avenger3 = new Thor();
        

        System.out.println("=== BATALLA FINAL EN ENDGAME ===");

        avenger1.pelearContraThanos();
        avenger2.pelearContraThanos();
        avenger3.pelearContraThanos();
        avenger4.pelearContraThanos();
    }
}