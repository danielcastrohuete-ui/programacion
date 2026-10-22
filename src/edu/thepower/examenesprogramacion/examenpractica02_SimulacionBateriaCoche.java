package edu.thepower.examenesprogramacion;

import java.util.Scanner;

public class examenpractica02_SimulacionBateriaCoche {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double bateria;
        int trayectos;
        double totalConsumo = 0;
        double totalCargada = 0;
        double maxBateria = 0;
        double minBateria = 0;
        int avisos = 0;
        double energiaCargada;
        double energiaConsumida;
        do {
            System.out.print("Introducir batería inicial: ");
            bateria = sc.nextDouble();
            if (bateria < 0 || bateria > 80){
                System.out.println("La batería debe estar comprendida entre 0-80kWh");
            }
        }while (bateria < 0 || bateria > 80);
        do {
            System.out.print("Introducir número de trayectos: ");
            trayectos = sc.nextInt();
            if(trayectos < 0){
                System.out.println("Introducir un número de trayectos válido");
            }
        }while (trayectos < 0);
        maxBateria = bateria;
        minBateria = bateria;
        for (int i = 1; i <= trayectos; i++){
            System.out.println("Trayecto " + i + " de " + trayectos);
            do{
                System.out.print("Energía cargada: ");
                energiaCargada = sc.nextDouble();
            }while(energiaCargada < 0);
            bateria += energiaCargada;
            if (bateria > 80){
                bateria = 80;
            }
            totalCargada += energiaCargada;
            do {
                System.out.print("Energía consumida: ");
                energiaConsumida = sc.nextDouble();
                if (energiaConsumida > bateria){
                    System.out.println("Introducir consumo válido");
                }
            }while(energiaConsumida > bateria);
            bateria -= energiaConsumida;
            totalConsumo += energiaConsumida;
            if (bateria < 10){
                System.out.println("Batería baja");
                avisos++;
            }
            if(bateria > maxBateria){
                maxBateria = bateria;
            }
            if (bateria < minBateria){
                minBateria = bateria;
            }
        }
        System.out.println("SIMLUACIÓN BATERÍA COCHE ELÉCTRICO");
        System.out.println("----------------------------------");
        System.out.printf("Nivel final de la bateía: %.2f kWh %n" , bateria);
        System.out.printf("Energía total consumida: %.2f kWh %n" , totalConsumo);
        System.out.printf("Energía total cargada: %.2f kWh %n" , totalCargada);
        System.out.printf("Batería máxima: %.2f kWh %n" , maxBateria);
        System.out.printf("Batería mínima: %.2f kWh %n" , minBateria);
        System.out.printf("Avisos totales: %d %n" , avisos);
        sc.close();
    }
}
