package edu.thepower.tema03metodos_arrays_clases.T03E14depuracion_juego;
public class CombateRPG {
    public static int recibirAtaque(int vida, int escudo, int danio) {
        int danioReal = danio;
        if (escudo > 0) {
                /*
                danioReal = danio - escudo;
                if (danioReal < 0) {
                    danioReal = 0;
                }
                 */
            danioReal = danio - escudo < 0? 0 : danio - escudo;
        }
        if (danioReal > vida) {
            vida = 0;
        } else {
            vida = vida - danioReal;
        }
        return vida;
    }

    public static void main(String[] args) {
        int vida = 100;
        int escudo = 20;
        vida = recibirAtaque(vida, escudo, 35);
        System.out.println("Vida: " + vida);
        vida = recibirAtaque(vida, escudo, 10);
        System.out.println("Vida: " + vida);
    }
}