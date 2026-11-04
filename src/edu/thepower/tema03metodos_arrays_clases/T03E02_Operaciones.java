package edu.thepower.tema03metodos_arrays_clases;

import java.util.Scanner;
/*
1. Pedimos dos números al usuario y una operación (+, *, -, /)
 Crear una función a la que le pasamos los dos argumentos y nos tiene que devolver el resultado de hacer estas operaciones
2. Pedimos tres números racionales (double) y una operación (+, *, -, /)
 */
public class T03E02_Operaciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //solución de la parte 1
        int num1 = (int) pedirNumero(sc);
        int num2 = (int) pedirNumero(sc);
        char operacion = respuestaOperacion(sc);
        num2 = (int) validarDivisorNoO(num2, operacion, sc);
        int solucion1 = calcular(num1, num2, operacion);
        System.out.println(num1 + " " + operacion + " " + num2 + " = " + solucion1);

        //solución de la parte 2
        double n1 = pedirNumero(sc);
        double n2 = pedirNumero(sc);
        double n3 = pedirNumero(sc);
        operacion = respuestaOperacion(sc);
        n2 = validarDivisorNoO(n2, operacion, sc);
        n3 = validarDivisorNoO(n3, operacion, sc);
        double solucion2 = calcular(n1, n2, n3, operacion);
        System.out.printf("%,.2f %s %,.2f %2$s %,.2f = %,.2f" , n1, operacion, n2, n3, solucion2);

    }

    static double pedirNumero (Scanner sc){

        System.out.print("Introduzca un número: ");

        return sc.nextDouble();
    }

    static char respuestaOperacion (Scanner sc){

        char operacion;
        do {
            System.out.print("Introducir operación (+, *, -, /): ");
            operacion = sc.next().charAt(0);
            if (operacion != '+' && operacion != '+' && operacion != '*' && operacion != '-' && operacion != '/'){
                System.out.println(operacion + " no es una operación permitida (+, *, -, /)");
            }
        }while(operacion != '+' && operacion != '+' && operacion != '*' && operacion != '-' && operacion != '/');

        return operacion;
    }

    static int calcular (int num1, int num2, char operacion){

        /*
          return switch (operacion) {
            case '+' -> num1 + num2;
            case '*' -> num1 * num2;
            case '-' -> num1 - num2;
            case '/' -> num1 / num2;
            default -> -1;
          };
         */
        //a continuación optimizamos el código con un if else
        /*
        int solucion1 = 0;
        if(operacion == '+' || operacion == '-'){
            solucion1 = (int) calcular(num1, num2, 0, operacion);
        }else{
            solucion1 = (int) calcular(num1, num2, 0, operacion);
        }
        return solucion1;
         */
        //optimizamos aún más con un ternario
        return (int) calcular(num1, num2, operacion == '+' || operacion == '-'? 0: 1, operacion);
    }

    static double validarDivisorNoO (double num2, char operacion, Scanner sc){

        if (operacion == '/') {

            while (num2 == 0) {
                if (num2 == 0) {
                    System.out.print("Introduce un número distinto de 0: ");
                    num2 = sc.nextDouble();
                }

            }
        }

        return num2;
    }

    static double calcular (double n1, double n2, double n3, char operacion){

        return switch (operacion){
            case '+' -> n1 + n2 + n3;
            case '*' -> n1 * n2 * n3;
            case '-' -> n1 - n2 - n3;
            case '/' -> n1 / n2 / n3;
            default -> -1;
        };
    }
}