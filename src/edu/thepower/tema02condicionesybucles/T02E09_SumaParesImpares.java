package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

public class T02E09_SumaParesImpares {
    public static void main() {
        int num;
        int pares = 0;
        int impares = 0;
        int i = 0;
        Scanner sc = new Scanner(System.in);

        do{
            System.out.print("Intrduce un número: ");
            num = sc.nextInt();
            if (num != 0){
                if (num % 2 == 0){
                    pares += num;
                }else {
                    impares += num;
                }
                i++;
            }

        }while (num != 0);

        System.out.println("Suma de pares " + pares);
        System.out.println("Suma de impares " + impares);
        System.out.println("Cantidad de números introducidos " + i);
    }
}
