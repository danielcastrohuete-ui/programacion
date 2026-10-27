package tema03metodos_arrays_clases;

import java.util.Scanner;

public class T03E09_MiniSpotify {
    public static void main(String[] args) {
        String[] canciones = {
                "Ruina",
                "Fantasía",
                "A 300",
                "Los Benjamins",
                "Corazón Frío",
                "Glock",
                "Cangri",
                "No Soy",
                "Bajo Mundo",
                "Fendi"
        };

        String[] artistas = {
                "Xiyo Fernandez",
                "JC Reyes",
                "JC Reyes",
                "Xiyo Fernandez",
                "Luar La L",
                "Luar La L",
                "Slayter",
                "Slayter",
                "JC Reyes & Luar La L",
                "Xiyo Fernandez & Slayter"
        };

        int[] reproducciones = {
                38,
                24,
                18,
                31,
                45,
                9,
                37,
                16,
                41,
                29
        };

        int[] duraciones = {
                210,
                215,
                198,
                240,
                225,
                260,
                210,
                195,
                235,
                220
        };
        Scanner sc = new Scanner(System.in);
        //mostrar por consola biblioteca de canciones
        listarCanciones(canciones, artistas, reproducciones, duraciones);
        masEscuchas(reproducciones);
    }
    static void listarCanciones(String[] canciones, String[] artistas, int[] reproducciones, int[] duraciones){
        System.out.println("==Playlist==");
        for (int i = 0; i < canciones.length; i++){
            System.out.println((i+1) + "º. Canción: " + canciones[i]);
            System.out.println("Artista: " + artistas[i]);
            System.out.printf("Reproducciones: %,d millones%n", reproducciones[i]);
            System.out.printf("Duración %d:%d seg%n", (duraciones[i]/60), duraciones[i]%60);
            System.out.println("");
        }
    }
    //localizar la cación con más reproducciones y mostrar su titulo, artista y numero de escuchas
    static int masEscuchas(int[] reproducciones){
        int maxRepros = 0;
        for (int i = 0; i < reproducciones.length; i++){
            if(reproducciones[i] > reproducciones[maxRepros]){
                maxRepros = i;
            }
        }
     return maxRepros;
    }
}
