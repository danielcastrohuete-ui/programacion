package edu.thepower.tema03metodos_arrays_clases.T03E14depuracion_juego;

import java.util.Arrays;
public class Inventario {
    public static int eliminar(String[] objetos, int posicion, int cantidad) {
        int cantidadDevolver = cantidad;
        if (objetos != null
            && cantidad > 0
            && cantidad <= objetos.length
            && posicion >= 0
            && posicion < cantidad) {
            for (int i = posicion; i < cantidad - 1; i++) {
                objetos[i] = objetos[i + 1];
            }
            cantidadDevolver = cantidad -1;
            objetos[cantidadDevolver] = null;
        }else {
            cantidadDevolver = 0;
        }

        return cantidadDevolver;
    }
    public static void main(String[] args) {
        //String[] mochila = {"Espada", "Pocion", "Escudo", "Llave", null};
        String[] mochila  = {"Espada", "Pocion", "Escudo", null, null};
        //String[] mochila = {};
        int cantidad = 3;
        cantidad = eliminar(mochila, 1, cantidad);
        System.out.println(Arrays.toString(mochila));
        System.out.println("Número de elementos del array: " + cantidad);
    }
}