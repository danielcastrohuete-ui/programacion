package edu.thepower.tema03metodos_arrays_clases;

import java.util.Scanner;

public class T03E04_ArrayParesImpares {
    public void main(String[] args) {
        int[] numeros = new int[10];
        int i = 0;
        int impar = 0;
        int par = 0;
        int sumaPares = 0;
        int sumaImpares = 0;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Introduce un número: ");
            numeros[i] = sc.nextInt();
            i++;
        }while(i < numeros.length && numeros[i-1] != 0);

        for(i = 0; i < numeros.length && numeros[i] != 0; i++){
            if (numeros[i] % 2 == 0){
                par++;
                sumaPares += numeros[i];
            }else{
                impar++;
                sumaImpares += numeros[i];
            }
        }

        System.out.println("El total de pares es: " + par);
        System.out.println("El total de impares es: " + impar);
        System.out.println("La suma de impares es: " + sumaPares);
        System.out.println("La suma de impares es: " + sumaImpares);
    }
}
