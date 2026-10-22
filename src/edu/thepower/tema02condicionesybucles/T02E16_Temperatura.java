package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

public class T02E16_Temperatura {
    static void main(String[] args) {
        double temperatura;
        int totalTemperaturas = 0;
        double temperaturaMax = 0;
        double temperaturaMin = 0;
        int diasTemperaturaMas25 = 0;
        int diasTemperaturaMenos10 = 0;
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 7; i++){
            System.out.print("Introduce la temperatura del día " + i + ": ");
            temperatura = sc.nextDouble();
            totalTemperaturas += temperatura;
            if (i == 1){
                temperaturaMax = temperatura;
                temperaturaMin = temperatura;
            }else {
                if (temperatura > temperaturaMax){
                    temperaturaMax = temperatura;
                }
                if (temperatura < temperaturaMin) {
                    temperaturaMin = temperatura;
                }
            }
            if (temperatura > 25){
                diasTemperaturaMas25++;
            }
            if (temperatura < 10){
                diasTemperaturaMenos10++;
            }
        }
        System.out.printf("Temperatura media: %.1fº%n", totalTemperaturas);
        System.out.printf("Temperatura máxima: %.1fº%n", temperaturaMax);
        System.out.printf("Temperatura mínima: %.1fº%n", temperaturaMin);
        System.out.printf("Dias con más de 25º: %.1fº%n", diasTemperaturaMas25);
        System.out.printf("Dias con menos de 10º: %.1fº%n", diasTemperaturaMenos10);

        sc.close();
    }
}
