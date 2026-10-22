package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

public class T02E10_TablaMultiplicar {
    public static void main(String[] args) {
        int numero = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un número: ");
        numero = sc.nextInt();
        System.out.println("Tabla del número " + numero);
        System.out.println("=====================");
        for (int i = 0; i <= 10; i++) {
            System.out.println(numero + "x" + i + " = " + numero * i);
        }
    }
}
