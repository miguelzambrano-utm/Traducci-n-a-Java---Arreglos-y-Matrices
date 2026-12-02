/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio8;

/**
 *
 * @author Jose Miguel Zambrano Aguirre
 */
import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[4][4];
        int i, j, suma = 0;

        for (i = 0; i < 4; i++) {
            for (j = 0; j < 4; j++) {
                System.out.print("Ingrese valor [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        System.out.println("Diagonal principal:");

        for (i = 0; i < 4; i++) {
            System.out.print(matriz[i][i] + " ");
            suma = suma + matriz[i][i];
        }

        System.out.println();

        System.out.println("Suma de la diagonal principal: " + suma);

        sc.close();
    }
}