package edu.thepower.tema03metodos_arrays_clases;

public class T03E07_RotarDerecha {
    public static void main(String[] args) {
        int[] numeros = {6, 9, -1, 4, 10, -5};
        int auxiliar = numeros[numeros.length - 1];
        for (int i = (numeros.length - 1); i > 0; i--){
            numeros[i] = numeros[i-1];
        }
        numeros[0] = auxiliar;
        for (int n : numeros){
            System.out.print(n + " ");
        }
    }
}