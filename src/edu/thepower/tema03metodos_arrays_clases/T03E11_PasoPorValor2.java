package edu.thepower.tema03metodos_arrays_clases;

public class T03E11_PasoPorValor2 {
    public static void main(String[] args) {
        int numero = 5;
        int[] datos = {10, 20, 30};
        int[] copia = datos;
        modificar(numero, datos);
        System.out.println("A: " + numero);
        System.out.println("B: " + mostrarArray(datos));
        System.out.println("C: " + mostrarArray(copia));
        transformar(datos, copia);
        System.out.println("D: " + mostrarArray(datos));
        System.out.println("E: " + mostrarArray(copia));
        copia = new int[]{1, 2, 3};
        modificar(copia[0], copia);
        System.out.println("F: " + mostrarArray(copia));
        System.out.println("G: " + mostrarArray(datos));
    }
    static void modificar(int n, int[] valores) {
        n = n + 10;
        valores[0] = valores[0] + n;
        valores = new int[]{100, 200, 300};
        valores[1] = n;
    }
    static void transformar(int[] a, int[] b) {
        a[1] = a[0] + b[2];
        b = new int[]{7, 8, 9};
        b[0] = a[1];
        a = b;
        a[2] = 50;
    }
    static String mostrarArray(int[] numeros){
        String contenido = new String();
        for (int n : numeros)
            contenido += (n + " ");
        return contenido;
    }
}
