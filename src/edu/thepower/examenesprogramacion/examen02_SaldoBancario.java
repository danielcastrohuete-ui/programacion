package edu.thepower.examenesprogramacion;

import java.util.Scanner;

public class examen02_SaldoBancario {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo;//en esta variable se guardará el saldo final
        int meses;//número de meses que se van a simular
        double ingresos;//en esta variable se guardarán los ingresos del mes
        double gastos;//en esta variable se guardarán los gastos del mes
        double totalIngresos = 0;
        double totalGastos = 0;
        double saldoMaximo;
        double saldoMinimo;
        int mesesSaldoNegativo = 0;

        System.out.print("Introducir saldo inicial: ");
        saldo = sc.nextDouble();

        do {
            System.out.print("Introducir número de meses que desea simular: ");
            meses = sc.nextInt();
            if(meses < 0){
                System.out.println("Introducir un número de meses válido");//mostramos mensaje de error si introduce un número de meses negativo
            }
        }while (meses < 0);
        saldoMaximo = saldo;
        saldoMinimo = saldo;
        for (int i = 1; i <= meses; i++){
            System.out.println("Mes " + i + " de " + meses);
            do{
                System.out.print("Ingresos del mes: ");
                ingresos = sc.nextDouble();
                if (ingresos < 0){
                    System.out.println("Introducir ingresos válidos");//mostramos mensaje de error si introduce ingresos negativos
                }
            }while(ingresos < 0);
            saldo += ingresos;
            totalIngresos += ingresos;
            do {
                System.out.print("Gastos del mes: ");
                gastos = sc.nextDouble();
                if (gastos < 0){
                    System.out.println("Introducir gastos válidos");//mostramos mensaje de error si introduce gastos negativos
                }
            }while(gastos < 0);
            saldo -= gastos;
            totalGastos += gastos;
            if (saldo < 0){
                System.out.println("Penalización por saldo negativo (-20€)");//mostramos que ese mes se le penalizará por saldo negativo
                saldo -= 20;//restamos la penalización de ese mes a su saldo final
                mesesSaldoNegativo++;//añadimos 1 unidad al acumulador de meses en negativo
            }
            /*
            a continuación asignamos a saldo máximo o saldo mínimo el saldo de este mes si es necesario
             */
            if(saldo > saldoMaximo){
                saldoMaximo = saldo;
            }
            if (saldo < saldoMinimo){
                saldoMinimo = saldo;
            }
        }
        System.out.println("RESUMEN SIMULACIÓN");
        System.out.println("==================");
        System.out.printf("Saldo final: %.2f € %n" , saldo);
        System.out.printf("Ingresos totales: %.2f € %n" , totalIngresos);
        System.out.printf("Gastos totales: %.2f € %n" , totalGastos);
        System.out.printf("Saldo máximo: %.2f € %n" , saldoMaximo);
        System.out.printf("Saldo mínimo: %.2f € %n" , saldoMinimo);
        System.out.printf("Número de meses en saldo negativo: %d %n" , mesesSaldoNegativo);
        sc.close();
    }
}