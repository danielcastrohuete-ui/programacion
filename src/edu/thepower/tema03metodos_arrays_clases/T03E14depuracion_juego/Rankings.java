package edu.thepower.tema03metodos_arrays_clases.T03E14depuracion_juego;

public class Rankings {
    public static int buscarGanador(int[] puntos) {
        // Se presupone un array no vacío.
        int ganador = 0;
        for (int i = 1; i < puntos.length; i++) {
            if (puntos[i] > puntos[ganador]) {
                ganador = i;
            }
        }
        return ganador;
    }
    public static void main(String[] args) {
        String[] jugadores = {"Ada", "Leo", "Mia", "Alex"};
        int[] puntos = {150, 220, 220, 180};
        int ganador = buscarGanador(puntos);
        System.out.println("Ganador: " + jugadores[ganador]);
    }
}
