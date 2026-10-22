package edu.thepower.tema02condicionesybucles;

import java.util.Scanner;

public class T02E11_TablasMultiplicar1a10 {
    public static void main(String[] args) {
        for (int i = 0; i <= 10; i++) {
            System.out.println(" ");
            System.out.println("Tabla del " + i + ":");
            System.out.println("=====================");
            for (int j = 0; j < 11; j++) {
                System.out.println(i + "x" + j + " = " + j * i);
            }
        }
    }
}