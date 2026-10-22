package edu.thepower.tema01variablesyoperadores;

public class T01E07_MediaNotas {
    public static void main(String[] args) {
        int nota1 = 7;
        int nota2 = 4;
        int nota3 = 6;
        double media = (double) (nota1 + nota2 + nota3) / 3;

        System.out.println("La media es: " + media);
        System.out.println("¿Aprobado? " + (media >= 5));
    }
}
