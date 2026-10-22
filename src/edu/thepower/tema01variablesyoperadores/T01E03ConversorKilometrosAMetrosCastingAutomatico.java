package edu.thepower.tema01variablesyoperadores;

public class T01E03ConversorKilometrosAMetrosCastingAutomatico {
    public static void main(String[] args) {
        int kilometros = (int) 12.5;
        double kilometrosDouble = kilometros;
        kilometrosDouble += 2.5;
        System.out.println("La distancia total en Km es: " + kilometrosDouble + "Km");
    }
}
