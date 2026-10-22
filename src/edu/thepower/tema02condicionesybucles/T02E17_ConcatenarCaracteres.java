package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

public class T02E17_ConcatenarCaracteres {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String mensaje = "";
        int num;
        char caracter;

        do {
            System.out.print("Introducir número de caracteres: ");
            num = sc.nextInt();
            if (num < 0){
                System.out.println("El número debe ser positivo");
            }
        }while(num < 0);

        for (int i = 1; i <= num; i++){
            System.out.print("Introducir caracter: ");
            caracter = sc.next().charAt(0);
            mensaje += caracter;
            System.out.println("Llevas " + i + " de " + num + " caracteres");
        }
        System.out.println("La cadena introducida es: " + mensaje);

    }
}