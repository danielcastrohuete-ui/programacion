package edu.thepower.tema03metodos_arrays_clases.T03E14depuracion_juego;

public class EquipoHeroesTest {

    // Contadores de resultados.
    private static int total = 0;
    private static int pasadas = 0;
    private static int falladas = 0;

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println(" PRUEBAS DE EQUIPO HEROES");
        System.out.println("====================================");

        // =========================================
        // BLOQUE 1. PRUEBAS DEL METODO CURAR
        // =========================================

        probarCurar(
                "Curacion habitual",
                new Heroe("Guerrero", 50), 70
        );

        probarCurar(
                "Curacion hasta 100 puntos",
                new Heroe("Guerrero", 80), 100
        );

        probarCurar(
                "Curacion por encima de 100 puntos",
                new Heroe("Guerrero", 100), 120
        );

        probarCurar(
                "Curacion de un heroe sin vida",
                new Heroe("Guerrero", 0), 20
        );

        probarCurar(
                "Curacion de un heroe con un punto de vida",
                new Heroe("Guerrero", 1), 21
        );

        probarCurar(
                "Curacion hasta el maximo valor de int",
                new Heroe("Guerrero", Integer.MAX_VALUE - 20),
                Integer.MAX_VALUE
        );

        probarCurar(
                "Heroe null",
                null, 0
        );

        // =========================================
        // BLOQUE 2. PRUEBAS DEL METODO SUSTITUIR
        // =========================================

        probarSustituir(
                "Sustituir el primer heroe",
                crearEquipo(), 0,
                new Heroe("Mago", 100), true
        );

        probarSustituir(
                "Sustituir un heroe intermedio",
                crearEquipo(), 1,
                new Heroe("Mago", 100), true
        );

        probarSustituir(
                "Sustituir el ultimo heroe",
                crearEquipo(), 2,
                new Heroe("Mago", 100), true
        );
        /*
        probarSustituir(
                "Sustituir una posicion null",
                new Heroe[]{new Heroe("Guerrero", 50), null},
                1, new Heroe("Mago", 100), true
        );
        */
        Heroe[] equipo = crearEquipo();

        probarSustituir(
                "Sustituir un heroe por si mismo",
                equipo, 0, equipo[0], true
        );

        equipo = crearEquipo();

        probarSustituir(
                "Sustituir por otro heroe del mismo equipo",
                equipo, 1, equipo[0], true
        );

        probarSustituir(
                "Equipo null",
                null, 0,
                new Heroe("Mago", 100), false
        );

        probarSustituir(
                "Equipo de longitud cero",
                new Heroe[]{}, 0,
                new Heroe("Mago", 100), false
        );

        probarSustituir(
                "Posicion negativa",
                crearEquipo(), -1,
                new Heroe("Mago", 100), false
        );

        probarSustituir(
                "Posicion igual a la longitud del array",
                crearEquipo(), 3,
                new Heroe("Mago", 100), false
        );

        probarSustituir(
                "Posicion extremadamente grande",
                crearEquipo(), Integer.MAX_VALUE,
                new Heroe("Mago", 100), false
        );

        probarSustituir(
                "Nuevo heroe null",
                crearEquipo(), 1, null, false
        );

        // =========================================
        // BLOQUE 3. PRUEBAS DE PREPARAREQUIPO
        // =========================================

        probarPrepararEquipo(
                "Equipo habitual de dos heroes",
                new Heroe[]{
                        new Heroe("Guerrero", 50),
                        new Heroe("Explorador", 80)
                },
                "[Mago: 100, Explorador: 80]",
                true, 70
        );

        probarPrepararEquipo(
                "Equipo de un unico heroe",
                new Heroe[]{
                        new Heroe("Guerrero", 50)
                },
                "[Mago: 100]",
                true, 70
        );

        probarPrepararEquipo(
                "Equipo de tres heroes",
                crearEquipo(),
                "[Mago: 100, Explorador: 80, Arquero: 60]",
                true, 70
        );

        // Dos posiciones apuntan al mismo objeto.
        Heroe guerrero = new Heroe("Guerrero", 50);

        probarPrepararEquipo(
                "Dos posiciones comparten el mismo heroe",
                new Heroe[]{guerrero, guerrero},
                "[Mago: 100, Guerrero: 70]",
                true, 70
        );

        probarPrepararEquipo(
                "Segunda posicion null",
                new Heroe[]{
                        new Heroe("Guerrero", 50), null
                },
                "[Mago: 100, null]",
                true, 70
        );

        probarPrepararEquipo(
                "Primera posicion null",
                new Heroe[]{
                        null, new Heroe("Explorador", 80)
                },
                "[null, Explorador: 80]",
                false, 0
        );

        probarPrepararEquipo(
                "Equipo de longitud cero",
                new Heroe[]{},
                "[]",
                false, 0
        );

        probarPrepararEquipo(
                "Equipo null",
                null,
                "null",
                false, 0
        );

        mostrarResumen();
    }

    // =============================================
    // PRUEBAS DEL METODO CURAR
    // =============================================

    private static void probarCurar(
            String descripcion,
            Heroe heroe,
            int vidaEsperada) {

        mostrarCabecera("curar", descripcion);

        String estadoInicial = describirHeroe(heroe);
        String estadoEsperado = "null";

        // Conservamos una referencia al objeto original.
        Heroe referenciaOriginal = heroe;

        if (heroe != null) {
            estadoEsperado = heroe.nombre + ": " + vidaEsperada;
        }

        boolean hayExcepcion = false;
        String excepcion = "Ninguna";

        try {

            EquipoHeroes.curar(heroe);

        } catch (Exception e) {

            hayExcepcion = true;
            excepcion = e.getClass().getSimpleName();
        }

        String estadoObtenido = describirHeroe(heroe);

        boolean estadoCorrecto =
                estadoEsperado.equals(estadoObtenido);

        boolean referenciaCorrecta =
                heroe == referenciaOriginal;

        System.out.println("ESTADO INICIAL");
        System.out.println(estadoInicial);

        System.out.println("RESULTADO ESPERADO");
        System.out.println(estadoEsperado);

        System.out.println("RESULTADO OBTENIDO");
        System.out.println(estadoObtenido);

        mostrarComprobaciones(
                estadoCorrecto,
                referenciaCorrecta,
                hayExcepcion,
                excepcion
        );
    }

    // =============================================
    // PRUEBAS DEL METODO SUSTITUIR
    // =============================================

    private static void probarSustituir(
            String descripcion,
            Heroe[] equipo,
            int posicion,
            Heroe nuevoHeroe,
            boolean sustitucionValida) {

        mostrarCabecera("sustituir", descripcion);

        // Guardamos el estado inicial del equipo.
        String estadoInicial = describirEquipo(equipo);

        // Copiamos las referencias originales.
        Heroe[] referenciasOriginales = copiarArray(equipo);

        // Guardamos el estado de los objetos originales.
        String objetosOriginales =
                describirEquipo(referenciasOriginales);

        String nuevoHeroeOriginal =
                describirHeroe(nuevoHeroe);

        // Construimos el array esperado de referencias.
        Heroe[] equipoEsperado = copiarArray(equipo);

        if (sustitucionValida) {
            equipoEsperado[posicion] = nuevoHeroe;
        }

        // Guardamos el estado esperado ANTES de
        // ejecutar el metodo que vamos a probar.
        String estadoEsperado = describirEquipo(equipoEsperado);

        boolean hayExcepcion = false;
        String excepcion = "Ninguna";

        try {

            EquipoHeroes.sustituir(
                    equipo, nuevoHeroe, posicion
            );

        } catch (Exception e) {

            hayExcepcion = true;
            excepcion = e.getClass().getSimpleName();
        }

        String estadoObtenido = describirEquipo(equipo);

        // Comprobamos nombres y vidas.
        boolean estadoCorrecto =
                estadoEsperado.equals(estadoObtenido);

        // Comprobamos las referencias de todo el array.
        boolean referenciasCorrectas =
                compararReferencias(equipoEsperado, equipo);

        // Comprobamos que sustituir no haya modificado
        // los atributos de los heroes originales.
        boolean objetosIntactos =
                objetosOriginales.equals(
                        describirEquipo(referenciasOriginales)
                )
                        && nuevoHeroeOriginal.equals(
                        describirHeroe(nuevoHeroe)
                );

        System.out.println("ESTADO INICIAL");
        System.out.println("Equipo: " + estadoInicial);
        System.out.println("Posicion: " + posicion);
        System.out.println("Nuevo heroe: " + nuevoHeroeOriginal);

        System.out.println("RESULTADO ESPERADO");
        System.out.println("Equipo: " + estadoEsperado);

        System.out.println("RESULTADO OBTENIDO");
        System.out.println("Equipo: " + estadoObtenido);

        System.out.println("Objetos originales intactos: "
                + textoResultado(objetosIntactos));

        mostrarComprobaciones(
                estadoCorrecto && objetosIntactos,
                referenciasCorrectas,
                hayExcepcion,
                excepcion
        );
    }

    // =============================================
    // PRUEBAS DEL METODO PREPARAREQUIPO
    // =============================================

    private static void probarPrepararEquipo(
            String descripcion,
            Heroe[] equipo,
            String estadoEsperado,
            boolean preparacionValida,
            int vidaOriginalEsperada) {

        mostrarCabecera("prepararEquipo", descripcion);

        String estadoInicial = describirEquipo(equipo);

        // Guardamos las referencias originales.
        Heroe[] referenciasOriginales = copiarArray(equipo);

        // Conservamos el heroe original de la posicion 0.
        // Asi podemos examinarlo despues de sustituirlo.
        Heroe heroeOriginal = null;

        if (equipo != null && equipo.length > 0) {
            heroeOriginal = equipo[0];
        }

        String heroeOriginalAntes =
                describirHeroe(heroeOriginal);

        String heroeOriginalEsperado =
                heroeOriginalAntes;

        if (preparacionValida) {
            heroeOriginalEsperado =
                    heroeOriginal.nombre + ": "
                            + vidaOriginalEsperada;
        }

        boolean hayExcepcion = false;
        String excepcion = "Ninguna";

        try {

            EquipoHeroes.prepararEquipo(equipo);

        } catch (Exception e) {

            hayExcepcion = true;
            excepcion = e.getClass().getSimpleName();
        }

        String estadoObtenido = describirEquipo(equipo);

        // Comprobamos nombres y vidas de todo el equipo.
        boolean estadoCorrecto =
                estadoEsperado.equals(estadoObtenido);

        // Comprobamos que el heroe original fue curado,
        // aunque ya no se encuentre en la posicion 0.
        boolean curacionCorrecta =
                heroeOriginalEsperado.equals(
                        describirHeroe(heroeOriginal)
                );

        boolean referenciasCorrectas = true;

        if (preparacionValida) {

            // La posicion 0 debe contener un objeto nuevo.
            if (equipo[0] == null) {
                referenciasCorrectas = false;
            }

            // El nuevo objeto no debe ser ninguno
            // de los objetos que ya estaban en el equipo.
            for (int i = 0; i < referenciasOriginales.length; i++) {
                if (equipo[0] == referenciasOriginales[i]) {
                    referenciasCorrectas = false;
                }
            }

            // Las restantes posiciones deben conservar
            // exactamente sus referencias originales.
            for (int i = 1; i < equipo.length; i++) {
                if (equipo[i] != referenciasOriginales[i]) {
                    referenciasCorrectas = false;
                }
            }

        } else {

            // Si la operacion es invalida,
            // todas las referencias deben conservarse.
            referenciasCorrectas =
                    compararReferencias(
                            referenciasOriginales, equipo
                    );
        }

        System.out.println("ESTADO INICIAL");
        System.out.println("Equipo: " + estadoInicial);
        System.out.println("Heroe original: " + heroeOriginalAntes);

        System.out.println("RESULTADO ESPERADO");
        System.out.println("Equipo: " + estadoEsperado);
        System.out.println("Heroe original: " + heroeOriginalEsperado);

        System.out.println("RESULTADO OBTENIDO");
        System.out.println("Equipo: " + estadoObtenido);
        System.out.println("Heroe original: "
                + describirHeroe(heroeOriginal));

        System.out.println("Curacion del heroe original: "
                + textoResultado(curacionCorrecta));

        mostrarComprobaciones(
                estadoCorrecto && curacionCorrecta,
                referenciasCorrectas,
                hayExcepcion,
                excepcion
        );
    }

    // =============================================
    // METODOS AUXILIARES
    // =============================================

    /*
     * Crea un equipo nuevo para cada prueba.
     * Evita que una prueba afecte a las siguientes.
     */
    private static Heroe[] crearEquipo() {

        Heroe[] equipo = {
                new Heroe("Guerrero", 50),
                new Heroe("Explorador", 80),
                new Heroe("Arquero", 60)
        };

        return equipo;
    }

    /*
     * Devuelve el nombre y la vida de un heroe.
     * Tambien permite representar un heroe null.
     */
    private static String describirHeroe(Heroe heroe) {

        String resultado = "null";

        if (heroe != null) {
            resultado = heroe.nombre + ": " + heroe.vida;
        }

        return resultado;
    }

    /*
     * Representa el contenido completo de un equipo.
     * No necesita que Heroe implemente toString().
     */
    private static String describirEquipo(Heroe[] equipo) {

        String resultado = "null";

        if (equipo != null) {

            resultado = "[";

            for (int i = 0; i < equipo.length; i++) {

                resultado += describirHeroe(equipo[i]);

                if (i < equipo.length - 1) {
                    resultado += ", ";
                }
            }

            resultado += "]";
        }

        return resultado;
    }

    /*
     * Crea un nuevo array que contiene las mismas
     * referencias que el array original.
     *
     * IMPORTANTE:
     * No crea copias de los objetos Heroe.
     */
    private static Heroe[] copiarArray(Heroe[] equipo) {

        Heroe[] copia = null;

        if (equipo != null) {

            copia = new Heroe[equipo.length];

            for (int i = 0; i < equipo.length; i++) {
                copia[i] = equipo[i];
            }
        }

        return copia;
    }

    /*
     * Comprueba si dos arrays contienen exactamente
     * las mismas referencias en las mismas posiciones.
     */
    private static boolean compararReferencias(
            Heroe[] esperado,
            Heroe[] obtenido) {

        boolean iguales = true;

        if (esperado == null && obtenido == null) {

            iguales = true;

        } else if (esperado == null || obtenido == null) {

            iguales = false;

        } else if (esperado.length != obtenido.length) {

            iguales = false;

        } else {

            for (int i = 0; i < esperado.length; i++) {

                if (esperado[i] != obtenido[i]) {
                    iguales = false;
                }
            }
        }

        return iguales;
    }

    /*
     * Muestra la cabecera de una prueba.
     */
    private static void mostrarCabecera(
            String metodo, String descripcion) {

        total++;

        System.out.println();
        System.out.println("------------------------------------");
        System.out.println("PRUEBA " + total + ": " + descripcion);
        System.out.println("METODO: " + metodo);
        System.out.println("------------------------------------");
    }

    /*
     * Muestra el resultado de las comprobaciones
     * y actualiza los contadores.
     */
    private static void mostrarComprobaciones(
            boolean estadoCorrecto,
            boolean referenciasCorrectas,
            boolean hayExcepcion,
            String excepcion) {

        boolean pruebaCorrecta =
                estadoCorrecto
                        && referenciasCorrectas
                        && !hayExcepcion;

        System.out.println();
        System.out.println("COMPROBACIONES");

        System.out.println("Estado de los objetos: "
                + textoResultado(estadoCorrecto));

        System.out.println("Referencias: "
                + textoResultado(referenciasCorrectas));

        System.out.println("Sin excepciones: "
                + textoResultado(!hayExcepcion));

        System.out.println("Excepcion esperada: Ninguna");
        System.out.println("Excepcion obtenida: " + excepcion);

        if (pruebaCorrecta) {
            pasadas++;
        } else {
            falladas++;
        }

        System.out.println();
        System.out.println("RESULTADO FINAL: "
                + textoResultado(pruebaCorrecta));
    }

    /*
     * Convierte un resultado booleano en un texto.
     */
    private static String textoResultado(boolean correcto) {

        String resultado;

        if (correcto) {
            resultado = "OK";
        } else {
            resultado = "FALLO";
        }

        return resultado;
    }

    /*
     * Muestra el resumen global de las pruebas.
     */
    private static void mostrarResumen() {

        System.out.println();
        System.out.println("====================================");
        System.out.println(" RESUMEN FINAL");
        System.out.println("====================================");

        System.out.println("Total de pruebas: " + total);
        System.out.println("Pruebas pasadas:  " + pasadas);
        System.out.println("Pruebas falladas: " + falladas);

        if (falladas == 0) {
            System.out.println("TODAS LAS PRUEBAS SUPERADAS");
        } else {
            System.out.println("EL CODIGO NECESITA REVISION");
        }
    }
}