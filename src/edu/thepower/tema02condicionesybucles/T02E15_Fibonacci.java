package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

public class T02E15_Fibonacci {
    static void main(String[] args) {
        int numero;
        int numero1 = 0;
        int numero2 = 1;
        int siguiente;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Introduzca un número (positivo): ");
            numero = sc.nextInt();
            if (numero < 0) {
                System.out.println("El número debe ser positivo.");
            }

        } while (numero < 0);

        for (int i = 0; i < numero; i++ ) {
            System.out.print(numero1 + " ");
            siguiente = numero1 + numero2;
            numero1 = numero2;
            numero2 = siguiente;
        }
    }
}