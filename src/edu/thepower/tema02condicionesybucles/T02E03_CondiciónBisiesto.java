package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

public class T02E03_CondiciónBisiesto {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int ano;

        String mensaje1 = ("Es año bisiesto.");
        String mensaje2 = ("No es año bisiesto.");

        System.out.println("Introduzca año: ");

        ano = sc.nextInt();

        if (ano % 400 == 0){

            System.out.println(mensaje1);

        } else if (ano % 100 == 0 && ano % 4 != 0) {

            System.out.println(mensaje1);

        }else{

            System.out.println(mensaje2);

        }

    }
}
