package edu.thepower.tema02condicionesybucles;

public class T02E01_PrácticaCondición {
    static void main(String[] args) {
        int numero1 = 12;
        int numero2 = 6;

        if (numero1>numero2) {
            System.out.println(numero1 + " es mayor que " + numero2);
        } else if (numero1 < numero2) {
            System.out.println(numero1 + " es menor que " + numero2);
            } else {
            System.out.println(numero1 + " es igual a " + numero2);
        }
    }
}