/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.groupf.q4.b;

import java.util.concurrent.TimeUnit;

/**
 *
 * @author osama
 */
public class Q4B {

    public static void main(String[] args) {


        double porridgeVolume = 2.0; // in liters
        double milkVolume = 2.0; // in liters
        double cupVolume = 0.5; // in liters

        int porridgeFeedings = (int) (porridgeVolume / cupVolume);
        int milkFeedings = (int) (milkVolume / cupVolume);

        long totalTime = (porridgeFeedings * 45) + (milkFeedings * 30); // in minutes
        long hours = TimeUnit.MINUTES.toHours(totalTime);
        long minutes = totalTime % 60;

        System.out.println("Total time for the baby to finish both porridge and milk: " + hours + " hours and " + minutes + " minutes.");
    }
}

    

