/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio5;

/**
 * @author Jose Miguel Zambrano Aguirre
 */

import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[12];
        int i, numero;

        for (i = 0; i < 12; i++) {

            do {
                System.out.print("Ingrese un numero positivo: ");
                numero = sc.nextInt();

            } while (numero <= 0);

            numeros[i] = numero + i;
        }

        System.out.println("Arreglo modificado:");

        for (i = 0; i < 12; i++) {

            System.out.println("Posicion " + i + ": " + numeros[i]);
        }

        sc.close();
    }
}