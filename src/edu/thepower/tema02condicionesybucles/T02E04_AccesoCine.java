package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

public class T02E04_AccesoCine {
    public static void main(String[] args) {

        int edad;
        int edadMinima;
        char acompanado;
        boolean acceso = false;//variable para identificar si se permite el acceso

        Scanner sc = new Scanner(System.in);

        System.out.print("Indícame tu edad: ");
        edad = sc.nextInt();
        if (edad < 100 && edad > 8){
            System.out.println("Introducir edad mínima: ");
            edadMinima = sc.nextInt();
            if (edad >= edadMinima){
             acceso = true;
            }else{
                if (edad >= 12){
                    System.out.println("¿Vienes acompañado? (S/N) ");
                    acompanado = sc.next().charAt(0);
                    if(acompanado == 'S' || acompanado == 's'){
                        acceso = true;
                    }

                }
            }
            /*
            if (acceso){
                System.out.println("Acceso permitido");
            }else{
                System.out.println("Acceso denegado");
            }*/
            //implementación evaluación condición de acceso utilizando operador ternario
            System.out.println("Acceso " + (acceso?"permitido":"denegado"));
        }else{
            System.out.println("Edad no válida");
        }

    }
}