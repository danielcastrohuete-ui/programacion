package edu.thepower.tema03metodos_arrays_clases.T03E13mini_spotify;

public class Cancion {
    //Atributos de clase
    private static int cancionesCreadas = 0;
    //Atributos/propiedades de instancia
    private String titulo;
    private String artista;
    private int reproducciones;
    private int duraciones;

    //Sobrecargas del constructor
    public Cancion(){
        this (null, null);
    }
    public Cancion (String titulo, String artista){
        this (titulo, artista, 0, 120);
    }

    //Constructor de la clase canción
    public Cancion (String titulo, String artista, int reproducciones, int duraciones){
        this.titulo = comprobarString(titulo);
        this.artista = comprobarString(artista);
        //no permitiremos reproducciones negativas
        if(reproducciones < 0){
            reproducciones = 0;
        }
        this.reproducciones =  reproducciones;
        //la duración por defecto será de 120 seg si recibimos un valor negativo o 0
        if (duraciones <= 0){
            duraciones = 120;
        }
        this.duraciones = duraciones;

        //sumo 1 al contador de objetos de tipo Cancion
        cancionesCreadas++;
    }

    //getters y setters de los atributos de clase/static
    public static int getCancionesCreadas() {
        return cancionesCreadas;
    }

    //getters y setters. Lectura y escritura de atributos de los objetos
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

    //asigna valor desconocido a titulo o artista cuando se intenta crear con un valor nulo o vacío
    private String comprobarString (String nombre){
        if(nombre == null || nombre.isBlank()){
            nombre = "desconocido";
        }

        return nombre;
    }
}