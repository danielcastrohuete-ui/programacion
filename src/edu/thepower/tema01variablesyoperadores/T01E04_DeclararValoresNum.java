package edu.thepower.tema01variablesyoperadores;

public class T01E04_DeclararValoresNum {
    public static void main(String[] args) {
        int numero = -30;
        boolean positivo = numero >= 0;
        boolean multiplo2 = numero % 2 == 0;
        boolean multiplo3 = numero %  3 == 0;
        System.out.println("¿Es positivo? " + positivo);
        System.out.println("¿Es múltiplo de 2? " + multiplo2);
        System.out.println("¿Es múltiplo de 3? "+ multiplo3);

    }
}
