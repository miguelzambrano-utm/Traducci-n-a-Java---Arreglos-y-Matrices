/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio3;

/**
 * @author Jose Miguel Zambrano Aguirre
 */

import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[15];

        int i, mayor, menor;
        int posMayor = 0, posMenor = 0;

        for (i = 0; i < 15; i++) {

            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        mayor = numeros[0];
        menor = numeros[0];

        for (i = 1; i < 15; i++) {

            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posMayor = i;
            }

            if (numeros[i] < menor) {
                menor = numeros[i];
                posMenor = i;
            }
        }

        System.out.println("Numero mayor: " + mayor);
        System.out.println("Numero menor: " + menor);
        System.out.println("Posicion del mayor: " + posMayor);
        System.out.println("Posicion del menor: " + posMenor);

        sc.close();
    }
}