package edu.thepower.tema02condicionesybucles;

import java.nio.channels.ClosedSelectorException;
import java.util.Scanner;

public class T02E02_CondiciónTemperatura {
    public static void main() {

        Scanner sc = new Scanner(System.in);

        double temperatura;

        String mensaje1 = "Temperatura fuera de rango";
        String mensaje2 = "Temperatura agradable";
        String mensaje3 = "Hace frío";
        String mensaje4 = "Está helando";
        String mensaje5 = "Hace calor";

        System.out.print("Introduzca temperatura: ");
        temperatura = sc.nextDouble();

        if (temperatura < 0) {

            System.out.println(mensaje4);

        }else if (temperatura >= 0 && temperatura < 10){

            System.out.println(mensaje3);

        }else if (temperatura > 25 && temperatura < 45){

            System.out.println(mensaje5);

        } else if (temperatura >= 10 && temperatura <= 25 ) {

            System.out.println(mensaje2);

        } else if (temperatura <=-15 || temperatura >= 45 )

            System.out.println(mensaje5);

        }
    }