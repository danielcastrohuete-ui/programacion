package tema03metodos_arrays_clases;

import java.util.Scanner;

/*
Pedimos 7 temperaturas luego hacemos un bucle para mostrar todas las temperaturas, la suma de las temperaturas, la temperatura media y la máxima.
 */

public class T03E05_EjercicioCasa {

    public void main(String[] args) {
        int[] temperatura = new int[7];
        int i = 0;;
        int sumaTemperaturas = 0;
        int temperaturaMaxima = -2147483648;
        Scanner sc = new Scanner(System.in);

        for (i = 0; i < temperatura.length; i++) {
            System.out.print("Introduzca la temperatura del día " + (i + 1) + " de la semana: ");
            temperatura[i] = sc.nextInt();
            if (temperatura[i] > temperaturaMaxima) {
                temperaturaMaxima = temperatura[i];
            }
        }

        for(i = 0; i < temperatura.length; i++){
            sumaTemperaturas += temperatura[i];
            System.out.println("La temperatura del día " + (i+1) + " es " + temperatura[i] + "º");
        }

        System.out.println("La media de temperaturas es: " + (sumaTemperaturas / temperatura.length));
        System.out.println("La temperatura máxima es: " + temperaturaMaxima);
        System.out.println("La suma de las temperaturas es: " + sumaTemperaturas);
    }
}