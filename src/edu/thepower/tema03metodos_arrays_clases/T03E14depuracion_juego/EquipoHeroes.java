package edu.thepower.tema03metodos_arrays_clases.T03E14depuracion_juego;

public class EquipoHeroes {
    public static void curar(Heroe personaje) {
        if (personaje != null) {
            personaje.vida += 20;
        }
    }
    /*
    public static void sustituir(Heroe personaje) {
        personaje = new Heroe("Mago", 100);
    }
     */


    public static void sustituir (Heroe[] equipo, Heroe heroe, int posicion) {
        if (equipo != null && equipo.length > 0
                && posicion >= 0 && posicion < equipo.length
                && heroe != null && equipo[posicion] != null) {
            equipo[posicion] = heroe;
        }
    }
    public static void prepararEquipo(Heroe[] equipo) {
        if (equipo != null && equipo.length > 0) {
            curar(equipo[0]);
            sustituir(equipo, new Heroe("Mago", 100), 0);
        }
    }
    public static void main(String[] args) {
        Heroe[] equipo = new Heroe[2];
        equipo[0] = new Heroe("Guerrero", 50);
        equipo[1] = new Heroe("Explorador", 80);
        prepararEquipo(equipo);
        System.out.println(equipo[0].nombre + ": " + equipo[0].vida);
        System.out.println(equipo[1].nombre + ": " + equipo[1].vida);
    }
}