package edu.thepower.tema01variablesyoperadores;

/*
Vamos a pedir al usuario que introduzca: nombre del producto, precio unitario y cantidad de unidades.
Tenemos el subtotal, el iva (21%) y el total. Mostramos el ticket de compra con este formato.
*/

import java.util.Scanner;

public class T01E10_TicketCompra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String producto;
        double precio;
        int unidades;

        System.out.print("Nombre del producto: ");
        producto = sc.nextLine();
        System.out.print("Precio unitario: ");
        precio = sc.nextDouble();
        System.out.print("Cantidad unidades: ");
        unidades = sc.nextInt();

        double subtotal = precio * unidades;
        double iva = subtotal * 21/100;

        System.out.printf("%s%n", "=============TICKET DE COMPRA=============");
        System.out.printf("%-20s%15s%n" , "Producto: " , producto);
        System.out.printf("%-20s%15.2f €%n" , "Precio unitario. " , precio);
        System.out.printf("%-20s%,15d%n" , "Cantidad: " , unidades);
        System.out.printf("-------------%n");
        System.out.printf("%-20s%15.2f €%n" , "Subtotal: " , subtotal);
        System.out.printf("%-20s%15.2f €%n" , "(Iva 21%): " , iva);
        System.out.printf("%-20s%15.2f €%n" , "Total: " , subtotal + iva);
    }
}