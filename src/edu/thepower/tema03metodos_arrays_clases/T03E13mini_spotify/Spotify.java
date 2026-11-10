package edu.thepower.tema03metodos_arrays_clases.T03E13mini_spotify;


public class Spotify {
    public static void main(String[] args) {
        Cancion cancion = new Cancion("Fantasía", "JC Reyes");
        cancion.reproducciones = 24;
        cancion.duraciones = 180;

        Cancion cancion1 = new Cancion();
        cancion1.reproducciones = 13;
        cancion1.duraciones = 210;

        cancion.mostrarCancion();
        System.out.println("Repros antes: " + cancion.reproducciones);
        //incrementar el número de repros después de escucharla
        cancion.reproducir();
        System.out.println("Repros actuales: " + cancion.reproducciones);
        cancion1.mostrarCancion();
        System.out.println("Repros antes: " + cancion1.reproducciones);
        //incrementar tmb
        cancion1.reproducir();
        System.out.println("Repros actuales: " + cancion1.reproducciones);

        System.out.println(cancion.titulo + " - " + cancion.artista);
        System.out.println(cancion1.titulo + " - " + cancion1.artista);

        //creación de array de objetos de la clase Cancion
        Cancion[] canciones = new Cancion[10];

        canciones[0] = new Cancion();
        canciones[0].titulo = "El infierno de tu gloria";
        canciones[0].artista = "Kaydy Cain";
        canciones[0].reproducciones = 5;
        canciones[0].duraciones = 190;

        canciones[1] = cancion;
        canciones[1] = cancion1;

        for (int i = 0; i < canciones.length; i++){
            if (canciones[i] != null){
                System.out.println(canciones[i].titulo + " - " + canciones[i].artista);
            }
        }
    }
}
