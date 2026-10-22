package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

/*
Simular el cajero de un banco que tiene 4 opciones:
1. consultar saldo
2. ingresar dinero
3. retirar dinero
4. salir
partimos de un saldo inicial de 1000€
 */

public class T02E14_BancoThePower {
    public static void main(String[] args) {
        double saldo = 1000;
        int opcion;
        double importe;
        int i = 0;
        String pin;
        String pinGuardado = "1234";
        Scanner sc = new Scanner(System.in);
        do {
            System.out.print("Introducir pin: ");
            pin = sc.nextLine();
            i++;
            if (!pin.matches(pinGuardado)){
                System.out.println("Llevas " + i + " de 3 intentos");
            }
            if (pin.length() != 4){
                System.out.println("Introducir código de 4 dígitos");
            }

        } while (i < 3 && !pin.matches(pinGuardado));
        if (pin.matches(pinGuardado)){
            System.out.println("Acceso permitido");
            do {
                System.out.println("Banco");
                System.out.println("------");
                System.out.println("1. consultar saldo");
                System.out.println("2. ingresar dinero");
                System.out.println("3. retirar dinero");
                System.out.println("4. salir");
                System.out.print("Introducir opción: ");
                opcion = sc.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.printf("El saldo actual es %,.2f €%n", saldo);
                        break;
                    case 2:
                        System.out.print("Introducir importe: ");
                        importe = sc.nextDouble();
                        if (importe < 0) {
                            System.out.println("El importe no puede ser negativo");
                        } else {
                            saldo += importe;
                            System.out.printf("El saldo actual es %,.2f €%n", saldo);
                        }
                        break;
                    case 3:
                        System.out.print("Introducir importe: ");
                        importe = sc.nextDouble();
                        if (importe < 0) {
                            System.out.println("El importe no puede ser negativo");
                        } else {
                            if (saldo >= importe) {
                                saldo -= importe;
                                System.out.printf("El saldo actual es %,.2f €%n", saldo);
                            } else {
                                System.out.println("Importe superior al saldo actual");
                            }
                        }
                        break;
                    case 4:
                        System.out.println("Vuelve pronto");
                        break;
                    default:
                        System.out.println("Opción no válida");
                }
            } while (opcion != 4);
            sc.close();
        }else {
            System.out.println("Usuario bloqueado");
        }
    }
}