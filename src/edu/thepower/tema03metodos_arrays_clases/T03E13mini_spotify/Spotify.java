package edu.thepower.tema03metodos_arrays_clases.T03E13mini_spotify;


public class Spotify {
    public static void main(String[] args) {
        Cancion cancion = new Cancion("Fantasía", "JC Reyes");
        System.out.println("Número de canciones creadas " + Cancion.getCancionesCreadas());

        //cancion.reproducciones = 24;
        //cancion.duraciones = 180;

        Cancion cancion1 = new Cancion();
        cancion1.setTitulo(null);
        cancion1.setArtista("");
        //cancion1.reproducciones = 13;
        //cancion1.duraciones = 210;

        cancion.mostrarCancion();
        System.out.println("Repros antes: " + cancion.getReproducciones());
        //incrementar el número de repros después de escucharla
        cancion.reproducir();
        System.out.println("Repros actuales: " + cancion.getReproducciones());
        cancion1.mostrarCancion();
        System.out.println("Repros antes: " + cancion1.getReproducciones());
        //incrementar tmb
        cancion1.reproducir();
        System.out.println("Repros actuales: " + cancion1.getReproducciones());

        System.out.println(cancion.getTitulo() + " - " + cancion.getArtista());
        System.out.println(cancion1.getTitulo() + " - " + cancion1.getArtista());

        //creación de array de objetos de la clase Cancion
        Cancion[] canciones = new Cancion[10];

        canciones[0] = new Cancion();
        canciones[0].setTitulo("El infierno de tu gloria");
        canciones[0].setArtista("Kaydy Cain");

        canciones[1] = cancion;
        canciones[1] = cancion1;

        for (int i = 0; i < canciones.length; i++){
            if (canciones[i] != null){
                canciones[i].mostrarCancion();
            }
        }

        Cancion cancion2 = new Cancion();
        Cancion cancion3 = new Cancion(null, null);

        cancion2.mostrarCancion();
        cancion3.mostrarCancion();

        System.out.println("Número de canciones creadas " + Cancion.getCancionesCreadas());

        //probar clase playlist
        Playlist playlist = new Playlist(5, "favoritas");
        playlist.mostrarPlaylist();
        if (playlist.estaLleno()){
            System.out.println("La playlist está llena");
        }

    }
}
