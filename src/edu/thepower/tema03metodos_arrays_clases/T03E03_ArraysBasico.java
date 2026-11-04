package edu.thepower.tema03metodos_arrays_clases;

import java.util.Scanner;

//array es una estructura de datos que contiene datos del mismo tipo
public class T03E03_ArraysBasico {
    public static void main(String[] args) {
        //declaración de arrays
        int[] numeros = {10,20,30,40,50};

        //acceder a un elemento dentro del array
        System.out.println("El 5º elemento del array es: " + numeros[4]);

        //como sabemos la longitud del array
        System.out.println("El array contiene: " + numeros.length + " números");

        //recorrer un array y mostrar su contenido
        for(int i = 0; i <  numeros.length; i++){
            System.out.println("El elemeto " + (i+1) + " es " + numeros[i]);
        }

        //declarar un array vacío
        String[] dias = new String[7];
        for (int i = 0 ; i < dias.length; i++){
            System.out.print("Dame el día " + (i+1) + " de la semana: ");
            Scanner sc = new Scanner(System.in);
            dias[i] = sc.next();
        }
        //mostrar contenido del array días utilizando un bucle for each
        for (String dia: dias){
            System.out.print(dia + " ");
        }
    }
}