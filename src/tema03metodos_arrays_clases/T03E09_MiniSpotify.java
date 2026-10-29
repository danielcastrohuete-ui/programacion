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
        //identificar la canción más escuchada
        masEscuchas(reproducciones);
        int maxRepros = masEscuchas(reproducciones);
        System.out.println("La canción más escuchada es: " + canciones[maxRepros]);
        System.out.println("Artista de la canción más escuchada: " + artistas[maxRepros]);
        System.out.println("Tiene " + reproducciones[maxRepros] + " millones de reproducciones");
        System.out.println("");

        //calcular repros totales, media de repros, contar cuantas canciones superan la media (se debe hacer con 3 métodos)
        totalRepros(reproducciones);
        int totalReproducciones = totalRepros(reproducciones);

        mediaRepros(reproducciones, totalReproducciones);
        double mediaReproducciones = mediaRepros(reproducciones, totalReproducciones);

        superaMedia(reproducciones, mediaReproducciones);
        int superaMedia = superaMedia(reproducciones, mediaReproducciones);

        System.out.println("El total de reproducciones es: " + totalReproducciones + " millones");
        System.out.println("La media de reproducciones es: " + mediaReproducciones + " millones");
        System.out.println(superaMedia + " superan la media");

        //pedimos el nombre de un artista y mostramos cuantas canciones tiene
        System.out.print("Introduce el nombre del artista que desea buscar: ");
        String buscarArtista = sc.nextLine().trim();

        buscarArtista(artistas, buscarArtista);
        int cancionesArtistaBuscado = buscarArtista(artistas, buscarArtista);

        /*
        if (cancionesArtistaBuscado == 0){
            System.out.println("El artista " + buscarArtista + " no tiene ninguna canción en la playlist");
        }else {
            System.out.println("El artista " + buscarArtista + " tiene: " + cancionesArtistaBuscado + " canciones");
        }
         */

        System.out.print( "El artista " + buscarArtista + (cancionesArtistaBuscado == 0? " no tiene ninguna canción en la biblioteca" : " tiene: " + cancionesArtistaBuscado + " canciones en la biblioteca"));

        //meter todas las canciones que superen la cantidad de repros que indique el usuario en la playlist
        System.out.print("Introducir número de reproducciones");
        int escuchas = sc.nextInt();
        crearPlaylist(reproducciones, escuchas);
        int[] playlist = crearPlaylist(reproducciones, escuchas);

        for (int posiPlaylist: playlist){

        }

        sc.close();
    }
    static void listarCanciones(String[] canciones, String[] artistas, int[] reproducciones, int[] duraciones){
        System.out.println("==Biblioteca de canciones==");
        for (int i = 0; i < canciones.length; i++){
            System.out.println((i+1) + "º. Canción: " + canciones[i]);
            System.out.println("Artista: " + artistas[i]);
            System.out.printf("Reproducciones: %,d millones%n", reproducciones[i]);
            System.out.printf("Duración %d:%d seg%n", (duraciones[i]/60), duraciones[i]%60);
            System.out.println("");
        }
    }
    //localizar la cación con más reproducciones y mostrar su título, artista y número de escuchas
    static int masEscuchas(int[] reproducciones){
        int maxRepros = 0;
        for (int i = 0; i < reproducciones.length; i++){
            if(reproducciones[i] > reproducciones[maxRepros]){
                maxRepros = i;
            }
        }
     return maxRepros;
    }
    static int totalRepros(int[] reproducciones){
        int sumaTotal = 0;
        for (int n: reproducciones){
            sumaTotal += n;
        }
        return sumaTotal;
    }
    static double mediaRepros(int[] reproducciones, int totalReproducciones){
        return totalReproducciones / reproducciones.length;
    }
    static int superaMedia(int[] reproducciones, double mediaReproducciones){
        int superaMedia = 0;
        for (int n: reproducciones){
            if (n > mediaReproducciones){
                superaMedia++;
            }
        }

        return superaMedia;
    }
    static int buscarArtista(String[] artistas, String buscarArtista){
        int cancionesArtistaBuscado = 0;
        for (String nombre: artistas){
            if (nombre.equalsIgnoreCase(buscarArtista)){
                cancionesArtistaBuscado++;
            }

        }
        return cancionesArtistaBuscado;
    }
    static int[] crearPlaylist (int[] reproducciones, int escuchas){
        int n = 0;
        for (int i = 0; i < reproducciones.length; i++){
            if (reproducciones[i] > escuchas){
                n++;
            }
        }
        int[] playlist = new int[n];
        for (int i = 0, j = 0; j < playlist.length; i++){
            if (reproducciones[i] > escuchas){
                playlist[j] = i;
                j++;
            }

        }
        return playlist;
    }
}
