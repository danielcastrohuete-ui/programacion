package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

/*
pedir numeros hasta que pongan 0 cuando ocurra mostrar cual ha sido el mayor y el menor
 */
public class T02E12_MayorMenor {
    public static void main(String[] args) {
        int mayor = -2_147_483_648;
        int menor = 2_147_483_647;
        int numero;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.print("Introduce un número (Pulse 0 para salir): ");
            numero = sc.nextInt();
            if (numero != 0) {
                if (numero < menor) {
                    menor = numero;
                }
                if (numero > mayor) {
                    mayor = numero;
                }
            }
        }while(numero != 0);
        System.out.println("El número mayor es " + mayor + " y el número menor es " + menor);
        sc.close();
    }
}