/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio2;

/**
 * @author Jose Miguel Zambrano Aguirre
 */

import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] numeros = new double[10];
        double suma = 0, promedio;
        int i;

        for (i = 0; i < 10; i++) {

            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = sc.nextDouble();

            suma = suma + numeros[i];
        }

        promedio = suma / 10;

        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);

        sc.close();
    }
}