package edu.thepower.tema01variablesyoperadores;

public class T01E08_FinalNumeros {
    public static void main(String[] args) {
        int unidades = 37;
        int precio = 1299;
        int resultado = unidades * precio;
        int descuento = resultado * 15 / 100;
        int iva = (resultado - descuento) * 21 / 100;
        int totalcent = resultado - descuento + iva;
        System.out.println("El importe sin descuento es: " + resultado / 100 + " €");
        System.out.println("El descuento es: " + descuento / 100 + " €");
        System.out.println("El importe con descuento es: " + (resultado - descuento)  / 100 + " €");
        System.out.println("El precio final es: " + totalcent / 100 + " €");
    }
}
