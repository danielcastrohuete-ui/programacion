package edu.thepower.tema03metodos_arrays_clases.T03E14depuracion_juego;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;

/**
 * Clase de pruebas unitarias básica (sin frameworks externos) para {@link RankingsV2}.
 * Verifica el comportamiento de buscarMaximo y la ejecución segura de main.
 */
public class RankingsV2Test {

    // Contadores globales del resumen de ejecución
    private static int totalPruebas = 0;
    private static int pruebasSuperadas = 0;
    private static int pruebasFallidas = 0;

    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("           INICIO DE BATERIA DE PRUEBAS - RankingsV2       ");
        System.out.println("==========================================================");

        // 1. Casos de funcionamiento habitual
        probarMaximoHabitualConEmpate();
        probarMaximoEnPrimeraPosicion();
        probarMaximoEnUltimaPosicion();

        // 2. Casos límite
        probarArrayUnElementoPositivo();
        probarArrayUnElementoNegativo();
        probarArrayConTodosIguales();

        // 3. Valores extremos
        probarValoresNegativosYCerros();
        probarLimitesEnteroMinMax();
        probarArrayGrande();

        // 4. Argumentos incorrectos
        probarArrayNulo();
        probarArrayVacio();

        // 5. Verificación de ejecución de main y no mutación
        probarEjecucionMainSinErrores();

        imprimirResumenFinal();
    }

    // =========================================================================
    // CASOS DE FUNCIONAMIENTO HABITUAL
    // =========================================================================

    private static void probarMaximoHabitualConEmpate() {
        int[] entrada = {150, 220, 220, 180};
        int esperado = 220;
        ejecutarPruebaValor(
                "Array habitual con empate en el valor máximo",
                "buscarMaximo(int[])",
                entrada,
                esperado
        );
    }

    private static void probarMaximoEnPrimeraPosicion() {
        int[] entrada = {500, 120, 300, 50};
        int esperado = 500;
        ejecutarPruebaValor(
                "Máximo ubicado en la primera posición del array",
                "buscarMaximo(int[])",
                entrada,
                esperado
        );
    }

    private static void probarMaximoEnUltimaPosicion() {
        int[] entrada = {10, 20, 30, 999};
        int esperado = 999;
        ejecutarPruebaValor(
                "Máximo ubicado en la última posición del array",
                "buscarMaximo(int[])",
                entrada,
                esperado
        );
    }

    // =========================================================================
    // CASOS LIMITE
    // =========================================================================

    private static void probarArrayUnElementoPositivo() {
        int[] entrada = {42};
        int esperado = 42;
        ejecutarPruebaValor(
                "Array de un solo elemento positivo",
                "buscarMaximo(int[])",
                entrada,
                esperado
        );
    }

    private static void probarArrayUnElementoNegativo() {
        int[] entrada = {-15};
        int esperado = -15;
        ejecutarPruebaValor(
                "Array de un solo elemento negativo",
                "buscarMaximo(int[])",
                entrada,
                esperado
        );
    }

    private static void probarArrayConTodosIguales() {
        int[] entrada = {75, 75, 75, 75};
        int esperado = 75;
        ejecutarPruebaValor(
                "Array donde todos los elementos tienen el mismo valor",
                "buscarMaximo(int[])",
                entrada,
                esperado
        );
    }

    // =========================================================================
    // VALORES EXTREMOS
    // =========================================================================

    private static void probarValoresNegativosYCerros() {
        int[] entrada = {-100, -25, 0, -5, -1};
        int esperado = 0;
        ejecutarPruebaValor(
                "Array con números negativos y cero como máximo",
                "buscarMaximo(int[])",
                entrada,
                esperado
        );
    }

    private static void probarLimitesEnteroMinMax() {
        int[] entrada = {Integer.MIN_VALUE, -1, 0, Integer.MAX_VALUE};
        int esperado = Integer.MAX_VALUE;
        ejecutarPruebaValor(
                "Array con valores extremos Integer.MIN_VALUE e Integer.MAX_VALUE",
                "buscarMaximo(int[])",
                entrada,
                esperado
        );
    }

    private static void probarArrayGrande() {
        int longitud = 10_000;
        int[] entrada = new int[longitud];
        for (int i = 0; i < longitud; i++) {
            entrada[i] = i - 5_000; // Rango de -5000 a 4999
        }
        entrada[7_777] = 123_456;
        int esperado = 123_456;

        ejecutarPruebaValor(
                "Array grande (10.000 elementos) con máximo intercalado",
                "buscarMaximo(int[])",
                entrada,
                esperado
        );
    }

    // =========================================================================
    // ARGUMENTOS INCORRECTOS
    // =========================================================================

    private static void probarArrayNulo() {
        ejecutarPruebaValor(
                "Array nulo",
                "buscarMaximo(int[])",
                null,
                -1
        );
    }

    private static void probarArrayVacio() {
        ejecutarPruebaValor(
                "Array vacío",
                "buscarMaximo(int[])",
                new int[] {},
                -1
        );
    }

    // =========================================================================
    // PRUEBA DE METODO MAIN Y COMPROBACION DE ESTADO
    // =========================================================================

    private static void probarEjecucionMainSinErrores() {
        totalPruebas++;
        int numeroPrueba = totalPruebas;
        String descripcion = "Ejecución de RankingsV2.main con argumentos vacíos";
        String metodoEvaluado = "main(String[])";
        String[] argumentos = new String[0];
        String estadoInicial = "Consola estándar activa; sin estado previo en RankingsV2";
        String resultadoEsperado = "Ejecución completada sin excepciones y con salida por consola no vacía";

        String resultadoObtenido = "No se completó la ejecución";
        String excepcionTexto = "Ninguna";
        boolean superada = false;

        PrintStream salidaOriginal = System.out;
        ByteArrayOutputStream bufferSalida = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(bufferSalida));
            RankingsV2.main(argumentos);
            System.setOut(salidaOriginal);

            String textoImpreso = bufferSalida.toString().trim();
            boolean noVacio = !textoImpreso.isEmpty();
            resultadoObtenido = "Ejecución sin errores; bytes impresos: " + bufferSalida.size();
            superada = noVacio;
        } catch (Throwable ex) {
            System.setOut(salidaOriginal);
            excepcionTexto = ex.getClass().getName() + ": " + ex.getMessage();
            resultadoObtenido = "Se lanzó una excepción inesperada";
            superada = false;
        }

        registrarResultado(superada);
        imprimirDetallePrueba(
                numeroPrueba,
                descripcion,
                metodoEvaluado,
                Arrays.toString(argumentos),
                estadoInicial,
                resultadoEsperado,
                resultadoObtenido,
                excepcionTexto,
                superada
        );
    }

    // =========================================================================
    // METODOS AUXILIARES DE EJECUCION E INFORME
    // =========================================================================

    /**
     * Ejecuta una prueba de buscarMaximo esperando un valor entero concreto
     * y verifica que el array de entrada no resulte modificado.
     */
    private static void ejecutarPruebaValor(
            String descripcion,
            String metodoEvaluado,
            int[] argumentos,
            int valorEsperado
    ) {
        totalPruebas++;
        int numeroPrueba = totalPruebas;

        int[] copiaInicial = (argumentos != null) ? Arrays.copyOf(argumentos, argumentos.length) : null;
        String estadoInicial = "Array inicial: " + formatearArrayCorto(copiaInicial);
        String resultadoEsperado = "Valor devuelto: " + valorEsperado + " | Array sin modificar";

        String resultadoObtenido = "Sin resultado";
        String excepcionTexto = "Ninguna";
        boolean superada = false;

        try {
            int obtenido = RankingsV2.buscarMaximo(argumentos);
            boolean arrayIntacto = Arrays.equals(copiaInicial, argumentos);

            resultadoObtenido = "Valor devuelto: " + obtenido
                    + " | Array intacto: " + arrayIntacto
                    + " | Contenido actual: " + formatearArrayCorto(argumentos);

            superada = (obtenido == valorEsperado) && arrayIntacto;
        } catch (Throwable ex) {
            excepcionTexto = ex.getClass().getName() + ": " + ex.getMessage();
            resultadoObtenido = "Excepción lanzada: " + ex.getClass().getSimpleName();
            superada = false;
        }

        registrarResultado(superada);
        imprimirDetallePrueba(
                numeroPrueba,
                descripcion,
                metodoEvaluado,
                formatearArrayCorto(copiaInicial),
                estadoInicial,
                resultadoEsperado,
                resultadoObtenido,
                excepcionTexto,
                superada
        );
    }

    /**
     * Ejecuta una prueba de buscarMaximo esperando una excepción específica
     * ante argumentos incorrectos o casos no válidos.
     */
    private static void ejecutarPruebaExcepcion(
            String descripcion,
            String metodoEvaluado,
            int[] argumentos,
            Class<? extends Throwable> excepcionEsperada
    ) {
        totalPruebas++;
        int numeroPrueba = totalPruebas;

        int[] copiaInicial = (argumentos != null) ? Arrays.copyOf(argumentos, argumentos.length) : null;
        String estadoInicial = "Array inicial: " + formatearArrayCorto(copiaInicial);
        String resultadoEsperado = "Excepción esperada: " + excepcionEsperada.getName();

        String resultadoObtenido = "No se lanzó ninguna excepción";
        String excepcionTexto = "Ninguna";
        boolean superada = false;

        try {
            int valorDevuelto = RankingsV2.buscarMaximo(argumentos);
            resultadoObtenido = "Devolvió el valor " + valorDevuelto + " sin lanzar excepción";
            superada = false;
        } catch (Throwable ex) {
            excepcionTexto = ex.getClass().getName() + ": " + ex.getMessage();
            resultadoObtenido = "Excepción lanzada: " + ex.getClass().getName();
            superada = excepcionEsperada.isInstance(ex);
        }

        registrarResultado(superada);
        imprimirDetallePrueba(
                numeroPrueba,
                descripcion,
                metodoEvaluado,
                formatearArrayCorto(copiaInicial),
                estadoInicial,
                resultadoEsperado,
                resultadoObtenido,
                excepcionTexto,
                superada
        );
    }

    /**
     * Actualiza los contadores de pruebas superadas o fallidas.
     */
    private static void registrarResultado(boolean superada) {
        boolean esSuperada = superada;
        if (esSuperada) {
            pruebasSuperadas++;
        } else {
            pruebasFallidas++;
        }
    }

    /**
     * Formatea un array para mostrarlo en consola sin saturar la salida en arrays grandes.
     */
    private static String formatearArrayCorto(int[] array) {
        String representacion;
        if (array == null) {
            representacion = "null";
        } else if (array.length > 20) {
            representacion = "int[len=" + array.length + "] (primeros 5: "
                    + Arrays.toString(Arrays.copyOf(array, 5)) + ")";
        } else {
            representacion = Arrays.toString(array);
        }
        return representacion;
    }

    /**
     * Imprime el reporte estandarizado de una prueba individual.
     */
    private static void imprimirDetallePrueba(
            int numero,
            String descripcion,
            String metodo,
            String argumentos,
            String estadoInicial,
            String resultadoEsperado,
            String resultadoObtenido,
            String excepciones,
            boolean superada
    ) {
        String estadoFinal = superada ? "OK" : "FALLO";
        System.out.println("----------------------------------------------------------");
        System.out.println("Prueba #" + numero + ": " + descripcion);
        System.out.println("  Método y argumentos : " + metodo + " | Args: " + argumentos);
        System.out.println("  Estado inicial      : " + estadoInicial);
        System.out.println("  Resultado esperado  : " + resultadoEsperado);
        System.out.println("  Resultado obtenido  : " + resultadoObtenido);
        System.out.println("  Excepciones         : " + excepciones);
        System.out.println("  Resultado           : " + estadoFinal);
    }

    /**
     * Imprime el resumen consolidado al finalizar todas las pruebas.
     */
    private static void imprimirResumenFinal() {
        System.out.println("==========================================================");
        System.out.println("                     RESUMEN DE PRUEBAS                   ");
        System.out.println("==========================================================");
        System.out.println("  Total de pruebas realizadas : " + totalPruebas);
        System.out.println("  Pruebas superadas (OK)      : " + pruebasSuperadas);
        System.out.println("  Pruebas fallidas (FALLO)    : " + pruebasFallidas);
        System.out.println("==========================================================");
    }
}