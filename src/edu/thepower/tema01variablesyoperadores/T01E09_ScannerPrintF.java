package edu.thepower.tema01variablesyoperadores;

import java.util.Scanner;

public class T01E09_ScannerPrintF {
    public static void main(String[] args) {
        System.out.printf("Hello %-20s! One kilobyte is %,10d bytes. Número decimal: %,.2f" , "World ", 1024 , 10000000.43444234);
        System.out.printf("%2$,3.2f %1$s" , "meters" , 1000.059);
        Scanner sc = new Scanner(System.in);
        System.out.print("Dime tu nombre: ");
        String nombre = sc.nextLine();
        System.out.println("Te llamas: " + nombre);
    }
}
