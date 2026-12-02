/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio6;

/**
 * @author Jose Miguel Zambrano Aguirre
 */

import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][4];
        int i, j;

        for (i = 0; i < 3; i++) {
            for (j = 0; j < 4; j++) {

                System.out.print("Ingrese valor [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        System.out.println("Matriz ingresada:");

        for (i = 0; i < 3; i++) {
            for (j = 0; j < 4; j++) {

                System.out.print(matriz[i][j] + "\t");
            }

            System.out.println();
        }

        sc.close();
    }
}