package edu.thepower.tema01variablesyoperadores;

public class T01E06_Overflow {
    public static void main() {
        byte numero1 = 100;
        byte numero2 = 100;
        byte resultado = (byte) (numero1 + numero2);
        System.out.println("El resultado es " + resultado + ".");
    }
}
