package tema03metodos_arrays_clases;

import java.util.Scanner;

/*
Pedimos dos números al usuario y calculamos usando un método la suma de todos los números comprendidos entre los 2 que da el usuario
 */
public class T03E01_MetodosPrueba {

    static int suma(int numero1, int numero2){
        int resultado = 0;
        for (int i = numero1; i <= numero2; i++){
            resultado += i;
        }
        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1;
        int num2;

        System.out.print("Introduce un número: ");
        num1 = sc.nextInt();

        do {
            System.out.print("Introduce un número mayor al primero: ");
            num2 = sc.nextInt();
            if (num2 <= num1){
                System.out.println("El número debe ser mayor al primero " + "(" + num1 + ")");
            }
        }while (num2 <= num1);

        System.out.println("La suma de los números comprendido entre " + num1 + " y " + num2 + " es: " + suma(num1, num2));
    }
}