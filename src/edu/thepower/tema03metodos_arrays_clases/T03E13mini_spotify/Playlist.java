package edu.thepower.tema03metodos_arrays_clases.T03E13mini_spotify;

public class Playlist {
    private Cancion[] canciones;
    private int cantidad;
    private String nombre;

    public Playlist (int capacidad, String nombre){
        if (nombre == null || nombre.isBlank()){
            nombre = "lista defecto";
        }
        this.nombre = nombre;

        if (capacidad <= 0){
            capacidad = 10;
        }
        canciones = new Cancion[capacidad];
        cantidad = 0;
    }
    public void mostrarPlaylist (){
        if (cantidad == 0){
            System.out.println("La playlist está vacía");
        }else{
            for(int i = 0; i < cantidad; i++){
                canciones[i].mostrarCancion();
            }
        }
    }
    public boolean estaLleno (){
        return cantidad == canciones.length;
    }
}
