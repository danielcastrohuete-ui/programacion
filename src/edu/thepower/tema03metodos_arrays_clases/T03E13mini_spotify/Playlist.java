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
        System.out.println(nombre);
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
    public int espaciosLibres (){
        return canciones.length - cantidad;
    }
    public int espacioOcupado (){
        return cantidad;
    }
    public boolean insertarCancion (Cancion cancion){
        boolean check = false;
        if(cancion != null && !estaLleno() ){
            canciones[cantidad++] = cancion;
            check = true;
        }
        return check;
    }
    private int buscarPorTitulo (String titulo) {
        int posicion = -1;
        if (titulo != null) {
            for (int i = 0; i < cantidad && posicion == -1; i++){
                if(canciones[i].getTitulo().equalsIgnoreCase(titulo.trim())){
                    posicion = i;
                }
            }
        }
        return posicion;
    }
    public Cancion devolverCancionBuscada (String titulo){
        Cancion cancion = new Cancion(null, null);
        int posicion = buscarPorTitulo(titulo);
        if (posicion != -1){
            cancion = canciones[posicion];
        }
        return cancion;
    }
}
