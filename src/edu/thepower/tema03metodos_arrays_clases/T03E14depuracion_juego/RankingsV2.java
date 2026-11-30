package edu.thepower.tema03metodos_arrays_clases.T03E14depuracion_juego;
/*
Modificacion de la clase Rankings donde mostraremos todos los posibles ganadores, incluso cuando hay empate.
 */
public class RankingsV2 {
    public static int buscarMaximo(int[] puntos) {
        int maxPuntos = -1;

        if (puntos != null
            && puntos.length > 0) {
            maxPuntos = puntos[0];
            for (int i = 1; i < puntos.length; i++) {
                if (puntos[i] > maxPuntos) {
                    maxPuntos = puntos[i];
                }
            }
        }
        return maxPuntos;
    }
    public static void main(String[] args) {
        String[] jugadores = {"Ada", "Leo", "Mia", "Alex"};
        int[] puntos = {150, 220, 220, 180};
        int puntosMax = buscarMaximo(puntos);
        System.out.println("Puntos máximos: " + puntosMax);

        // Recorremos el array de puntos para localizar las posiciones cuyo valor sea igual a maxPuntos.

        System.out.println("------RANKING------");
        for (int i = 0; i < puntos.length; i++) {

            if (puntos[i] == puntosMax) {
                System.out.println("Ganador: " + jugadores[i] + " | " + "Puntos: " + puntos[i]);
            }
        }
    }
}
