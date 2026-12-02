/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio1;

/**
 * @author Jose Miguel Zambrano Aguirre
 */

import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[10];
        int i;

        for (i = 0; i < 10; i++) {

            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        for (i = 0; i < 10; i++) {

            System.out.println("Posicion " + i + ": " + numeros[i]);
        }

        sc.close();
    }
}