package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

public class T02E05_EjemploSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion;
        String mensaje;
        System.out.print("Valoración (1-5): ");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                mensaje = "Muy insatisfecho";
                break;
            case 2:
                mensaje = "Insatisfecho";
                break;
            case 3:
                mensaje = "Neutro";
                break;
            case 4:
                mensaje = "Satisfecho";
                break;
            case 5:
                mensaje = "Muy satisfecho";
                break;
            default:
                mensaje = "Opción no válida";


        }
        System.out.println("La opción " + opcion + "corresponde a " + mensaje);
    }
}
