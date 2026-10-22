package edu.thepower.tema01variablesyoperadores;

public class T01E01_ConversorSegundosAMinutos {
    public static void main(String[] args) {
        int segundos = 333;
        int minutos = segundos / 60;//cantidad de minutos en variable segundos
        int segundosRestantes = segundos % 60;//segundos restantes
        System.out.println("En " + segundos + " segundos hay " + minutos + " minutos y " + segundosRestantes + " segundos.");

    }
}