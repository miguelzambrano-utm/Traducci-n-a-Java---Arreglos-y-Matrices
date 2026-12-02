/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio10;

/**
 *
 * @author Jose Miguel Zambrano Aguirre
 */
import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][5];
        int i, j, numero;

        for (i = 0; i < 3; i++) {
            for (j = 0; j < 5; j++) {
                System.out.print("Ingrese valor [" + i + "][" + j + "]: ");
                numero = sc.nextInt();

                matriz[i][j] = numero + (i * j);
            }
        }

        System.out.println("Matriz modificada:");

        for (i = 0; i < 3; i++) {
            for (j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }

            System.out.println();
        }

        sc.close();
    }
}