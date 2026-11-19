package edu.thepower.tema03metodos_arrays_clases.T03E13mini_spotify;

public class Playlist {
    private Cancion[] canciones;//array que contendrá la colección de canciones de la playlist
    private int cantidad;//contendrá el número de canciones incluidas en la playlist
    private String nombre;

    public Playlist (int capacidad, String nombre){
        if (nombre == null || nombre.isBlank()){
            nombre = "lista defecto";
        }
        this.nombre = nombre;

        /*
        si recibimos un valor negativo o = 0 para determinar la cantidad de canciones que va a contener la
        playlist se asigna por defecto un tamaño de 10 al array de canciones
         */
        if (capacidad <= 0){
            capacidad = 10;
        }
        canciones = new Cancion[capacidad];
        cantidad = 0;
    }

    //muestra las canciones que contiene la playlist
    public void mostrarPlaylist (){
        System.out.println(nombre + ": ");
        if (cantidad == 0){
            System.out.println("La playlist está vacía");
        }else{
            for(int i = 0; i < cantidad; i++){//cantidad determina número de posiciones ocupadas en el array
                canciones[i].mostrarCancion();
            }
        }
    }

    //indica si la playlist está completa
    public boolean estaLleno (){
        return cantidad == canciones.length;
    }

    //indica cuantas canciones más se pueden añadir a la playlist
    public int espaciosLibres (){
        return canciones.length - cantidad;
    }

    //indica cuantas canciones hay en la playlist
    public int espacioOcupado (){
        return cantidad;
    }

    /*
    incluir una canción en la playlist
    insertar canción devuelve true en caso de éxito y false si la operación no finaliza correctamente
     */
    public boolean insertarCancion (Cancion cancion){
        boolean check = false;
        if(cancion != null && !estaLleno() ){
            /*
            añadimos una canción a la lista e incrementamos el contador cantidad para llevar un
            control de número de canciones incluidas
             */
            canciones[cantidad++] = cancion;//++cantidad suma y después opera y cantidad++ opera y suma
            check = true;
        }
        return check;
    }

    /*
    busca una cancion en el array de canciones utilizando el titulo que se pasa como argumento
    devuelve la posicion que ocupa la cancion en la lista o -1 si no la encuentra
    ignora mayúsculas y minúsculas
    */
    private int buscarPorTitulo (String titulo) {
        int posicion = -1;
        if (titulo != null) {
            for (int i = 0; i < cantidad && posicion == -1; i++){
                if(canciones[i].getTitulo().equalsIgnoreCase(titulo)){
                    posicion = i;
                }
            }
        }
        return posicion;
    }

    /*
    busca una cancion en el array de canciones utilizando el titulo que se pasa como argumento
    y devuelve un objeto de tipo Cancion o null si no la encuentra
     */
    public Cancion devolverCancionBuscada (String titulo){
        Cancion cancion = new Cancion(null, null);
        int posicion = buscarPorTitulo(titulo);
        if (posicion != -1){
            cancion = canciones[posicion];
        }
        return cancion;
    }

    public boolean reemplazarCancion (String titulo, Cancion cancion){
        boolean check = false;
        int posicion = buscarPorTitulo(titulo);
        if (posicion != -1){
            check = true;
            canciones[posicion] = cancion;
        }
        return check;
    }
}
