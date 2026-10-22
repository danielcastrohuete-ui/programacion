package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

public class T02E05_EjemploSwitchExpression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion;
        String mensaje;
        System.out.print("Valoración (1-5): ");
        opcion = sc.nextInt();
        mensaje = switch (opcion) {
            case 1 -> "Muy insatisfecho";
            case 2 -> "Insatisfecho";
            case 3 -> "Neutro";
            case 4 -> "Satisfecho";
            case 5 -> "Muy satisfecho";
            default-> "Opción no válida";
        };
        System.out.println("La opción " + opcion + "corresponde a " + mensaje);
    }
}