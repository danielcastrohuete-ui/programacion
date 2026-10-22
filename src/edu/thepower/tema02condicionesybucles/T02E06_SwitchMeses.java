package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

/*
Pedimos num entero comprendido entr 1-12
devolvemos cuantos dias tiene el mes que corresponde al mes del numero
si el mes es febrero pedir el año para saber si es bisiesto
 */
public class T02E06_SwitchMeses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int mes;
        int numDias;
        System.out.print("Introduce el número de mes (1-12): ");
        mes = sc.nextInt();
        switch (mes){
            case 1,3,5,7,8,10,12:
                numDias = 31;
                break;
            case 4,6,9,11:
                numDias = 30;
                break;
            case 2:
                System.out.println("Introducir año: ");
                int ano = sc.nextInt();
                if (ano % 400 == 0 || ano % 4 == 0 && ano % 100 != 0){
                    numDias = 29;
                }else{
                    numDias = 28;
                }
                break;
            default:
                numDias = 0;
        }/*if (numDias == 0){
            System.out.println("Mes no válido");
        }else{
            System.out.println("El mes " + mes + " tiene " + numDias + " días");
        }
        */
        System.out.println(numDias == 0?"Mes no válido": "El mes " + mes + " tiene " + numDias + " días");
    }
}