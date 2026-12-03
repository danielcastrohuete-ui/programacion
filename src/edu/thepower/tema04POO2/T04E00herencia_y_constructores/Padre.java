package edu.thepower.tema04POO2.T04E00herencia_y_constructores;

public class Padre {
    public String mensajePadre = "Mensaje de la clase Hija";

    public Padre(String mensajePadre) {
        System.out.println("Constructor de la clase Padre");
        this.mensajePadre = mensajePadre;
    }
}
