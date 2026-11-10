package edu.thepower.tema03metodos_arrays_clases;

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
        int[] indiceBasico = crearIndice(reproducciones.length);
        int opcion;
        do {
            mostrarMenu();
            opcion = sc.nextInt();
            switch (opcion){
                case 1:
                    //mostrar por consola biblioteca de canciones
                    listarCanciones(canciones, artistas, reproducciones, duraciones);
                    break;
                case 2:
                    //identificar la canción más escuchada
                    int maxRepros = masEscuchas(reproducciones);
                    System.out.println("La canción más escuchada es: " + canciones[maxRepros]);
                    System.out.println("Artista de la canción más escuchada: " + artistas[maxRepros]);
                    System.out.println("Tiene " + reproducciones[maxRepros] + " millones de reproducciones");
                    System.out.println("");
                    break;
                case 3:
                    //calcular repros totales, media de repros, contar cuantas canciones superan la media (se debe hacer con 3 métodos)
                    int totalReproducciones = totalRepros(reproducciones);

                    double mediaReproducciones = mediaRepros(reproducciones, totalReproducciones);

                    int superaMedia = superaMedia(reproducciones, mediaReproducciones);

                    System.out.println("El total de reproducciones es: " + totalReproducciones + " millones");
                    System.out.println("La media de reproducciones es: " + mediaReproducciones + " millones");
                    System.out.println(superaMedia + " superan la media");
                    break;
                case 4:
                    //pedimos el nombre de un artista y mostramos cuantas canciones tiene
                    System.out.print("Introduce el nombre del artista que desea buscar: ");
                    sc.nextLine();
                    String buscarArtista = sc.nextLine().trim();

                    int cancionesArtistaBuscado = buscarArtista(artistas, buscarArtista);

                    /*
                    if (cancionesArtistaBuscado == 0){
                        System.out.println("El artista " + buscarArtista + " no tiene ninguna canción en la playlist");
                    }else {
                        System.out.println("El artista " + buscarArtista + " tiene: " + cancionesArtistaBuscado + " canciones");
                    }
                     */

                    //optimizamos el print a una sola línea
                    System.out.print( "El artista " + buscarArtista + (cancionesArtistaBuscado == 0? " no tiene ninguna canción en la biblioteca" : " tiene: " + cancionesArtistaBuscado + " canciones en la biblioteca"));
                    break;
                case 5:
                    //meter todas las canciones que superen la cantidad de repros que indique el usuario en la playlist
                    System.out.print("\nIntroducir número de reproducciones: ");
                    int escuchas = sc.nextInt();
                    int[] playlist = crearPlaylist(reproducciones, escuchas);
                    int indicePlaylist = 0;
                    System.out.println("");
                    System.out.println("==Playlist==");
                    for (int posiPlaylist: playlist){
                        indicePlaylist++;
                        System.out.println(indicePlaylist + ". " + canciones[posiPlaylist] + " de: " + artistas[posiPlaylist]);
                    }
                    System.out.println("");
                    break;
                case 6:
                    pruebasUnitarias();
                    break;
                case 7:
                    //ordenar las canciones de la más escuchada a la menos escuchada
                    sc.nextLine();
                    System.out.print("Desea ordenar de mayor a menor número de reproducciones ´desc´ o de menor a mayor reproducciones ´asc´: ");
                    String sentido = sc.nextLine().trim();
                    int[] indiceRepros = ordenarPorIndice(reproducciones, sentido);
                    listarPorIndice(indiceRepros, canciones, artistas, reproducciones, duraciones);
                    break;
                case 8:
                    //ordenar las canciones de la mayor duración a la menor
                    sc.nextLine();
                    System.out.print("Desea ordenar de mayor a menor duración ´desc´ o de menor a mayor duración ´asc´: ");
                    String sentidoDuraciones = sc.nextLine().trim();
                    int[] indiceDuracion = ordenarPorIndice(duraciones, sentidoDuraciones);
                    listarPorIndice(indiceDuracion, canciones, artistas, reproducciones, duraciones);
                    break;
                case 0:
                    System.out.println("Vuelva pronto.");
                    break;
            }


        }while(opcion != 0);

        sc.close();
    }
    /*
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
    */
    static void listarCanciones(String[] canciones, String[] artistas, int[] reproducciones, int[] duraciones){
        /*
        int[] indice = crearIndice(reproducciones.length);
         */
        listarPorIndice(null, canciones, artistas, reproducciones, duraciones);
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
        return (double) totalReproducciones / reproducciones.length;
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
    //método para control de pruebas
    static void testmasEscuchas (String nombreTest, int[] prueba, int valorEsperado){
        int valorDevuelto = masEscuchas(prueba);
        System.out.println("Prueba " + nombreTest);
        if (valorDevuelto == valorEsperado){
            System.out.println("Superada");
        }else{
            System.out.println("***ERROR***");
        }
        System.out.println("");
    }
    static void ordenar(int[] reproducciones, String[] canciones, String[] artistas, int[] duraciones){
        int tempRepros;
        String tempCanciones;
        String tempArtistas;
        int tempDuraciones;
        boolean cambio = true;
        for(int i = 0; i < reproducciones.length - 1 && cambio; i++){
            cambio = false;
            for (int j = 0; j < reproducciones.length - 1 - i; j++){
                if (reproducciones[j] < reproducciones[j+1]){
                    tempRepros = reproducciones[j];
                    tempCanciones = canciones[j];
                    tempArtistas = artistas[j];
                    tempDuraciones = duraciones[j];

                    reproducciones[j] = reproducciones[j+1];
                    canciones[j] = canciones[j+1];
                    artistas[j] = artistas[j+1];
                    duraciones[j] = duraciones[j+1];

                    reproducciones[j+1] = tempRepros;
                    canciones[j+1] = tempCanciones;
                    artistas[j+1] = tempArtistas;
                    duraciones[j+1] = tempDuraciones;

                    cambio = true;
                }
            }
        }
    }
    static int[] ordenarPorIndice (int[] reproducciones, String sentido){
        int[] indice = crearIndice(reproducciones.length);
        int temp;
        boolean cambio = true;
        for(int i = 0; i < reproducciones.length - 1 && cambio; i++){
            cambio = false;
            for (int j = 0; j < reproducciones.length - 1 - i; j++){
                if ((sentido.equalsIgnoreCase("desc") && reproducciones[indice[j]] < reproducciones[indice[j+1]]) || (sentido.equalsIgnoreCase("asc") && reproducciones[indice[j]] > reproducciones[indice[j+1]])){
                    temp = indice[j];
                    indice[j] = indice[j+1];
                    indice[j+1] = temp;
                    cambio = true;
                }
            }
        }
        return indice;
    }
    static void listarPorIndice(int[] indice, String[] canciones, String[] artistas, int[] reproducciones, int[] duraciones){
        System.out.println("==Biblioteca de canciones==");
        int indices;
        for (int i = 0; i < canciones.length; i++){
            if (indice == null){
                indices = i;
            }else{
                indices = indice[i];
            }
            System.out.println((i+1) + "º. Canción: " + canciones[indices]);
            System.out.println("Artista: " + artistas[indices]);
            System.out.printf("Reproducciones: %,d millones%n", reproducciones[indices]);
            System.out.printf("Duración %d:%d seg%n", (duraciones[indices]/60), duraciones[indices]%60);
            System.out.println("");
        }
    }
    static int[] crearIndice (int longitud){
        int[] indice = new int[longitud];
        for (int i = 0; i < longitud; i++){
            indice[i] = i;
        }
        return indice;
    }
    static void mostrarMenu(){
        System.out.print(
                "===MENÚ===\n" +
                "1. Mostrar biblioteca\n" +
                "2. Mostrar canción más escuchada\n" +
                "3. Mostrar estadísticas\n" +
                "4. Buscar canciones por artista\n" +
                "5. Crear playlist de éxitos\n" +
                "6. Pruebas unitarias métido masEscuchadas\n" +
                "7. Ordenar ranking por reproducciones\n" +
                "8. Ordenar ranking por duración\n" +
                "0. Salir\n" +
                "Opción: ");
    }
    static void pruebasUnitarias(){
        //automatización de pruebas

        //prueba en el propio main
                    /*
                    int[] prueba1 = {100,200,300};
                    int valorEsperado = 2;
                    int valorDevuelto = masEscuchas(prueba1);
                    if (valorDevuelto == valorEsperado){
                        System.out.println("Prueba masEscuchas superada");
                    }else{
                        System.out.println("***ERROR***");
                    }
                     */

        //prueba en un método
                    /*
                    String test1 = "Posición 0";
                    int[] prueba1 = {500,200,300};
                    int valorEsperado = 0;
                    testmasEscuchas(test1, prueba1, valorEsperado);

                    String test2 = "Posición 2";
                    int[] prueba2 = {0,0,1};
                    int valorEsperado2 = 2;
                    testmasEscuchas(test2, prueba2, valorEsperado2);
                     */

        //pruebas en un método que cubre todos los casos posibles (según IA)
        // 1. Casos estándar con números positivos
        testmasEscuchas("Máximo al principio", new int[]{100, 20, 30, 40}, 0);
        testmasEscuchas("Máximo en el medio", new int[]{10, 50, 30, 20}, 1);
        testmasEscuchas("Máximo al final", new int[]{5, 12, 8, 99}, 3);

        // 2. Casos límite de tamaño
        testmasEscuchas("Array de un solo elemento", new int[]{42}, 0);
        // Nota: Un array vacío con esta implementación devuelve 0 por cómo está inicializado maxRepros,
        // aunque en un diseño robusto idealmente lanzaría una excepción.
        testmasEscuchas("Array vacío (Caso límite)", new int[]{}, 0);

        // 3. Casos con elementos repetidos
        // Como usas '>', se queda con la *primera* aparición del máximo.
        testmasEscuchas("Máximo repetido al inicio y medio", new int[]{50, 10, 50, 30}, 0);
        testmasEscuchas("Máximo repetido al final", new int[]{10, 20, 50, 50}, 2);
        testmasEscuchas("Todos los elementos iguales", new int[]{5, 5, 5, 5}, 0);

        // 4. Casos con números negativos y ceros
        testmasEscuchas("Con números negativos (máximo es el menor negativo)", new int[]{-10, -50, -30, -20}, 0);
        testmasEscuchas("Mezcla de positivos, negativos y ceros", new int[]{-5, 0, 15, -20, 10}, 2);
        testmasEscuchas("Solo ceros", new int[]{0, 0, 0}, 0);
    }
}