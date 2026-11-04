package edu.thepower.tema03metodos_arrays_clases;

import java.util.Scanner;

/*
Pedimos 7 temperaturas luego hacemos un bucle para mostrar todas las temperaturas, la suma de las temperaturas, la temperatura media y la máxima.
 */

public class T03E05_EjercicioCasa {

    public void main(String[] args) {
        double[] temperatura = new double[7];
        int i = 0;;
        double sumaTemperaturas = 0;
        double temperaturaMaxima;
        double temperaturaMinima;
        int diasMas25 = 0;
        Scanner sc = new Scanner(System.in);

        for (i = 0; i < temperatura.length; i++) {
            System.out.print("Introduzca la temperatura del día " + (i + 1) + " de la semana: ");
            temperatura[i] = sc.nextInt();
        }

        temperaturaMaxima = temperatura[0];
        temperaturaMinima = temperatura[0];

        /*
        for(i = 0; i < temperatura.length; i++){
            sumaTemperaturas += temperatura[i];
            if (temperatura[i] > temperaturaMaxima){
                temperaturaMaxima = temperatura[i];
            }
            if (temperatura[i] < temperaturaMinima){
                temperaturaMinima = temperatura[i];
            }
            if (temperatura[i] > 25){
                diasMas25++;
            }
            System.out.println("La temperatura del día " + (i+1) + " es " + temperatura[i] + "º");
        }
         */
        for (double t: temperatura){
            sumaTemperaturas += t;
            if (t > temperaturaMaxima){
                temperaturaMaxima = t;
            }
            if (t < temperaturaMinima){
                temperaturaMinima = t;
            }
            if (t > 25){
                diasMas25++;
            }
            System.out.println("La temperatura del día es " + t + "º");
        }

        System.out.printf("La media de temperaturas es: %.2f º%n", (sumaTemperaturas / temperatura.length));
        System.out.printf("La temperatura máxima es: %.2f º%n", temperaturaMaxima);
        System.out.printf("La temperatura mínima es: %.2f º%n", temperaturaMinima);
        System.out.println("La suma de las temperaturas es: " + sumaTemperaturas);
        System.out.println("Días con temperatura mayor a 25º: " + diasMas25);

    }
}