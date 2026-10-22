package edu.thepower.examenesprogramacion;

import java.util.Scanner;

public class examenpractica01_FacturaLuz {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double consumo;
        char familia;
        double tarifa;
        double recargo = 0;
        double importeSinIVA = 0;
        double importeTotal = 0;
        boolean caracterFamiliaInvalido = false;
        double descuento = 0;
        double iva;


        do {
            System.out.print("Introducir consumo mensual: ");
            consumo = sc.nextDouble();
            if (consumo <= 100) {
                tarifa = 0.15;
            }else{
                tarifa = 0.20;
            }
            if (consumo > 250) {
                tarifa = 0.30;
            }
            if (consumo < 0){
                System.out.println("Introducir consumo válido (Debe ser mayor a cero)");
            }
        }while(consumo < 0);
        do {
            System.out.print("¿Perteneces a una familia numerosa?(S/N): ");
            familia = sc.next().charAt(0);
            caracterFamiliaInvalido = familia != 'S' && familia != 's' && familia != 'N' && familia != 'n';
            if (caracterFamiliaInvalido){
                System.out.println("Caracter inválido");
            }
        }while(caracterFamiliaInvalido);
        importeSinIVA = consumo * tarifa;
        if (consumo > 400){
         recargo = importeSinIVA * 0.1;
        }
        if (familia == 'S' || familia == 's'){
            descuento = (importeSinIVA + recargo) * 0.08;
        }
        iva = (importeSinIVA + recargo - descuento) * 0.21;
        importeTotal = importeSinIVA + iva;
        System.out.println("Importe sin IVA =  " + importeSinIVA);
        System.out.println("IVA (21%) = " + iva);
        System.out.println("Recargo = " + recargo + " €");
        System.out.println("Descuento = " + descuento + " €");
        System.out.println("Importe total = " + importeTotal);
    }
}