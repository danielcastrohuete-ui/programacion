package edu.thepower.tema03metodos_arrays_clases.T03E13mini_spotify;

public class Cancion {
    String titulo;
    String artista;
    int reproducciones;
    int duraciones;

    public Cancion(){
        this ("Desconocido", "Desconocido");
    }
    //Constructor de la clase canción
    public Cancion (String titulo, String artista){
        this.titulo = titulo;
        this.artista = artista;
    }
    //Métodos de instancia
    void mostrarCancion (){
        System.out.println("Canción " + titulo + " - " + artista);
    }
    void reproducir (){
        reproducciones++;
    }
}
