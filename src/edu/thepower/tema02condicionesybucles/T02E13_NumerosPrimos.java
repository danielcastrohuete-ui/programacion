package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

/*
pedir numeros hasta que pongan 0 y determinar para cada numero si es un numero primo
numero primo es un numero mayor a 1 y divisible solo entre el mismo y la unidad
 */
public class T02E13_NumerosPrimos {
    public static void main(String[] args) {
        int numero;
        Scanner sc = new Scanner(System.in);
        boolean esPrimo = true;
        do {
            System.out.print("Introduce un número (Pulse 0 para salir): ");
            numero = sc.nextInt();
            if (numero != 0) {
                /*
                for (int i = 2; i < numero; i++){
                    System.out.println("iteración del bucle " + (i - 1));
                    if (numero % i == 0){
                        esPrimo = false;
                        break;
                    }
                }

                 */
                for (int i = 2; i < numero && esPrimo; i++){
                    System.out.println("iteración del bucle " + (i - 1));
                    if (numero % i == 0){
                        esPrimo = false;
                    }
                }
                if(esPrimo){
                    System.out.println(numero + " es primo.");
                }else{
                    System.out.println(numero + " no es primo.");
                }
                esPrimo = true;//iniciamos la variable esPrimo a true antes de repetir el bucle
            }
        }while(numero != 0);
        sc.close();

    }
}
