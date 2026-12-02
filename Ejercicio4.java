/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio4;

/**
 * @author Jose Miguel Zambrano Aguirre
 */

import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[20];

        int i, pares = 0, impares = 0;
        int sumaPares = 0, sumaImpares = 0;

        for (i = 0; i < 20; i++) {

            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();

            if (numeros[i] % 2 == 0) {
                pares++;
                sumaPares = sumaPares + numeros[i];
            } else {
                impares++;
                sumaImpares = sumaImpares + numeros[i];
            }
        }

        System.out.println("Cantidad de pares: " + pares);
        System.out.println("Cantidad de impares: " + impares);
        System.out.println("Suma de pares: " + sumaPares);
        System.out.println("Suma de impares: " + sumaImpares);

        sc.close();
    }
}
