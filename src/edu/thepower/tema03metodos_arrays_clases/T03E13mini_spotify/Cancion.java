package edu.thepower.tema03metodos_arrays_clases.T03E13mini_spotify;

//atributos
public class Cancion {
    private String titulo;
    private String artista;
    private int reproducciones;
    private int duraciones;

    //Sobrecargas de Cancion
    public Cancion(){
        this ("Desconocido", "Desconocido");
    }
    public Cancion (String titulo, String artista){
        this (titulo, artista, 0, 0);
    }

    //Constructor de la clase canción
    public Cancion (String titulo, String artista, int reproducciones, int duraciones){
        this.titulo = comprobarString(titulo);
        this.artista = comprobarString(artista);

        if(reproducciones < 0){
            reproducciones = 0;
        }
        this.reproducciones =  reproducciones;

        if (duraciones < 0){
            duraciones = 120;
        }
        this.duraciones = duraciones;
    }

    //getters y setters. Lectura y escritura de atributos de la clase
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = comprobarString(titulo);
    }
    public String getArtista() {
        return artista;
    }
    public void setArtista(String artista){
        this.artista = comprobarString(artista);
    }
    public int getReproducciones() {
        return reproducciones;
    }

    //Métodos de instancia
    public void mostrarCancion (){
        System.out.println("Canción " + titulo + " - " + artista);
    }
    public void reproducir (){
        reproducciones++;
    }
    private String comprobarString (String nombre){
        if(nombre == null || nombre.isBlank()){
            nombre = "desconocido";
        }

        return nombre;
    }
}