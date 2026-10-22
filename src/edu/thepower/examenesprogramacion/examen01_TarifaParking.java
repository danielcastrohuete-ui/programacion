package edu.thepower.examenesprogramacion;

import java.util.Scanner;

public class examen01_TarifaParking {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double tarifaInicial = 2.50;
        double tarifa = 1.75;
        int horas;
        double totalBase;//en esta variable se guardará el importe antes del descuento
        double descuento = 0;
        double totalDescuento = 0;//en esta variable se guardará el importe después de realizarle el descuento
        double iva;
        char respuesta;//en esta variable se guardará la respuesta a la pregunta sobre la tarjeta de cliente
        boolean caracterInvalido;//esta variable tendrá valor true cuando el caracter introducido sea inválido
        double totalFinal;//en esta variable se guardará el importe después del descuento y el IVA

        do {
            System.out.print("Introducir horas de estancia:");
            horas = sc.nextInt();
            if (horas <= 0){
                System.out.println("Introducir un número de horas válido");
            }
        }while(horas <= 0);

        if (horas < 8){
            totalBase = tarifaInicial + (horas - 1) * tarifa;//se descuenta la hora inicial que ya se cobra en la tarifa inicial
        }else{
            totalBase = 15;
        }

        do {
            System.out.print("¿Tienes tarjeta de cliente?(S/N): ");
            respuesta = sc.next().charAt(0);
            caracterInvalido = respuesta != 'S' && respuesta != 's' && respuesta != 'N' && respuesta != 'n';//se asigna true al boolean si la respuesta no es válida
            if (caracterInvalido){
                System.out.println("Respuesta inválida");//se muestra mensaje de respuesta inválida
            }
        }while(caracterInvalido);
        /*
        a continuación se aplica el descuento si tiene tarjeta de cliente
         */
        if (respuesta == 'S' || respuesta == 's'){
            descuento = totalBase * 0.1;
        }
        totalDescuento = totalBase - descuento;
        iva = totalDescuento * 0.21;
        totalFinal = totalDescuento + iva;
        System.out.println("TICKET PARKING");
        System.out.println("==============");
        System.out.printf("Importe antes de descuento: %.2f € %n" , totalBase);
        System.out.printf("Descuento: %.2f € %n" , descuento);
        System.out.printf("Importe con descuento: %.2f € %n" , totalDescuento);
        System.out.printf("IVA (21%%): %.2f € %n" , iva);
        System.out.printf("Total: %.2f € %n" , totalFinal);
        sc.close();
    }
}