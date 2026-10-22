package edu.thepower.tema01variablesyoperadores;

public class T01E05_Divisiones {
    public static void main(String[] args) {
        int numero1 = 10;
        int numero2 = 3;
        double cociente = (double) numero1 / numero2;
        double resto = numero1 % numero2;
        System.out.println("El resultado de la división entre " + numero1 + " y " + numero2 + " es " + cociente + ".");
        System.out.println("El resto es "+ resto + ".");
    }
}
