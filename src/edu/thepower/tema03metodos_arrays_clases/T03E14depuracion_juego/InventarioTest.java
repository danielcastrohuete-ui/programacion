package edu.thepower.tema03metodos_arrays_clases.T03E14depuracion_juego;

import java.util.Arrays;

public class InventarioTest {

    private static int totalPruebas = 0;
    private static int pruebasPasadas = 0;
    private static int pruebasFallidas = 0;

    public static void main(String[] args) {
        System.out.println("=== INICIO DE BATERIA DE PRUEBAS: Inventario.eliminar ===\n");

        // --- CASOS NORMALES ---
        probarEliminacionNormal(
                "CP01 - Eliminar elemento en posicion intermedia",
                new String[]{"Espada", "Pocion", "Escudo", "Llave", null},
                1,
                4,
                new String[]{"Espada", "Escudo", "Llave", null, null},
                3
        );

        probarEliminacionNormal(
                "CP02 - Eliminar primer elemento (posicion 0)",
                new String[]{"Espada", "Pocion", "Escudo", "Llave"},
                0,
                4,
                new String[]{"Pocion", "Escudo", "Llave", null},
                3
        );

        probarEliminacionNormal(
                "CP03 - Eliminar ultimo elemento valido (posicion cantidad - 1)",
                new String[]{"Espada", "Pocion", "Escudo", "Llave"},
                3,
                4,
                new String[]{"Espada", "Pocion", "Escudo", null},
                3
        );

        // --- CASOS LIMITE ---
        probarEliminacionNormal(
                "CP04 - Array con un solo elemento y cantidad = 1",
                new String[]{"Espada"},
                0,
                1,
                new String[]{null},
                0
        );

        probarEliminacionNormal(
                "CP05 - Array lleno sin huecos null al final",
                new String[]{"A", "B", "C"},
                1,
                3,
                new String[]{"A", "C", null},
                2
        );

        probarEliminacionNormal(
                "CP06 - Cantidad menor que la longitud real del array (subconjunto activo)",
                new String[]{"A", "B", "C", "D", "E"},
                0,
                2,
                new String[]{"B", null, "C", "D", "E"},
                1
        );

        probarEliminacionNormal(
                "CP07 - Eliminar cuando el elemento a borrar ya es null",
                new String[]{"A", null, "C", null},
                1,
                3,
                new String[]{"A", "C", null, null},
                2
        );

        probarEliminacionNormal(
                "CP08 - Array de longitud 0 y cantidad 0 (deberia rechazar posicion 0)",
                new String[]{},
                0,
                0,
                new String[]{},
                0
        );

        // --- CASOS DE ERROR / EXCEPCIONES / ESTADOS INVALIDOS ---
        probarExcepcionEsperada(
                "CP09 - Posicion negativa (-1)",
                new String[]{"Espada", "Pocion", "Escudo"},
                -1,
                3,
                "IndexOutOfBoundsException o IllegalArgumentException"
        );

        probarExcepcionEsperada(
                "CP10 - Posicion igual a cantidad (fuera de rango activo)",
                new String[]{"Espada", "Pocion", "Escudo"},
                3,
                3,
                "IndexOutOfBoundsException o IllegalArgumentException"
        );

        probarExcepcionEsperada(
                "CP11 - Posicion mayor que la longitud del array",
                new String[]{"Espada", "Pocion"},
                5,
                2,
                "IndexOutOfBoundsException o IllegalArgumentException"
        );

        probarExcepcionEsperada(
                "CP12 - Cantidad negativa (-2)",
                new String[]{"Espada", "Pocion"},
                0,
                -2,
                "IllegalArgumentException o IndexOutOfBoundsException"
        );

        probarExcepcionEsperada(
                "CP13 - Cantidad igual a 0 con posicion 0",
                new String[]{"Espada", "Pocion"},
                0,
                0,
                "IllegalArgumentException o IndexOutOfBoundsException"
        );

        probarExcepcionEsperada(
                "CP14 - Cantidad mayor que objetos.length",
                new String[]{"Espada", "Pocion"},
                0,
                5,
                "IllegalArgumentException o IndexOutOfBoundsException"
        );

        /*se resolverá más tarde en el curso
        probarExcepcionEsperada(
                "CP15 - Array objetos es null",
                null,
                0,
                2,
                "NullPointerException o IllegalArgumentException"
        );
        */

        probarExcepcionEsperada(
                "CP16 - Cantidad igual a 1 pero posicion distinta de 0 (posicion 1)",
                new String[]{"Espada", "Pocion"},
                1,
                1,
                "IndexOutOfBoundsException o IllegalArgumentException"
        );

        System.out.println("\n=== RESUMEN ESTADISTICO ===");
        System.out.println("Total de pruebas: " + totalPruebas);
        System.out.println("Pruebas pasadas : " + pruebasPasadas);
        System.out.println("Pruebas fallidas: " + pruebasFallidas);
        double porcentaje = totalPruebas > 0 ? (pruebasPasadas * 100.0 / totalPruebas) : 0.0;
        System.out.printf("Porcentaje exito: %.2f%%%n", porcentaje);
    }

    private static void probarEliminacionNormal(
            String nombre,
            String[] entrada,
            int posicion,
            int cantidad,
            String[] arrayEsperado,
            int cantidadEsperada) {

        totalPruebas++;
        String[] copia = entrada == null ? null : Arrays.copyOf(entrada, entrada.length);
        String esperadoTexto = "array=" + Arrays.toString(arrayEsperado) + ", cantidad=" + cantidadEsperada;

        try {
            int cantidadObtenida = Inventario.eliminar(copia, posicion, cantidad);
            String obtenidoTexto = "array=" + Arrays.toString(copia) + ", cantidad=" + cantidadObtenida;

            boolean ok = Arrays.equals(copia, arrayEsperado) && (cantidadObtenida == cantidadEsperada);
            registrarResultado(nombre, esperadoTexto, obtenidoTexto, ok);
        } catch (Exception ex) {
            String obtenidoTexto = "Excepcion no esperada: " + ex.getClass().getSimpleName() + " (" + ex.getMessage() + ")";
            registrarResultado(nombre, esperadoTexto, obtenidoTexto, false);
        }
    }

    private static void probarExcepcionEsperada(
            String nombre,
            String[] entrada,
            int posicion,
            int cantidad,
            String excepcionEsperada) {

        totalPruebas++;
        String[] copia = entrada == null ? null : Arrays.copyOf(entrada, entrada.length);
        String esperadoTexto = "Lanzar " + excepcionEsperada;

        try {
            int cantidadObtenida = Inventario.eliminar(copia, posicion, cantidad);
            String obtenidoTexto = "NO lanzo excepcion; devolvio cantidad=" + cantidadObtenida
                    + ", array=" + Arrays.toString(copia);
            registrarResultado(nombre, esperadoTexto, obtenidoTexto, false);
        } catch (Exception ex) {
            // En tu implementacion actual, entradas invalidas suelen provocar ArrayIndexOutOfBoundsException
            // o NullPointerException sin validacion previa. Aqui marcamos como fallo si el metodo
            // no valida explicitamente o si lanza una excepcion inesperada.
            boolean esExcepcionControlada = (ex instanceof IllegalArgumentException);
            String obtenidoTexto = "Lanzo " + ex.getClass().getSimpleName();
            registrarResultado(nombre, esperadoTexto, obtenidoTexto, esExcepcionControlada);
        }
    }

    private static void registrarResultado(String nombre, String esperado, String obtenido, boolean paso) {
        if (paso) {
            pruebasPasadas++;
        } else {
            pruebasFallidas++;
        }
        String estadoFallo = paso ? "NO (PASO)" : "SI (FALLO)";

        System.out.println("--------------------------------------------------");
        System.out.println("Prueba   : " + nombre);
        System.out.println("Esperado : " + esperado);
        System.out.println("Obtenido : " + obtenido);
        System.out.println("Fallo?   : " + estadoFallo);
    }
}