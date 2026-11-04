package edu.thepower.tema03metodos_arrays_clases;

public class T03E10_PasoPorValor {
    public static void main(String[] args) {
        int numero = 10;
        int[] datos = {1, 2, 3};

        modificar(numero, datos);

        System.out.println(numero);
        for (int n: datos){
            System.out.print(n + " ");
        }
    }


    static void modificar(int n, int[] arr) {
        n = 20;
        arr[0] = 99;
        arr = new int[]{7, 8, 9};
    }
}
