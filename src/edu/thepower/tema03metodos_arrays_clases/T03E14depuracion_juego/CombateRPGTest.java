package edu.thepower.tema03metodos_arrays_clases.T03E14depuracion_juego;

public class CombateRPGTest {

    private static int totalPruebas = 0;
    private static int pruebasPasadas = 0;
    private static int pruebasFallidas = 0;

    public static void main(String[] args) {
            System.out.println("=== LISTADO DE PRUEBAS DE recibirAtaque ===\n");

            // Casos sin escudo (escudo <= 0)
            ejecutarPrueba("Sin escudo, ataque normal", 100, 0, 25, 75);
            ejecutarPrueba("Sin escudo, ataque igual a la vida", 50, 0, 50, 0);
            ejecutarPrueba("Sin escudo, ataque mayor a la vida", 40, 0, 100, 0);
            ejecutarPrueba("Sin escudo, danio cero", 80, 0, 0, 80);
            ejecutarPrueba("Escudo negativo, ataque normal", 100, -10, 30, 70);

            // Casos con escudo positivo (escudo > 0)
            ejecutarPrueba("Escudo mayor que el danio", 100, 50, 20, 100);
            ejecutarPrueba("Escudo igual que el danio", 100, 40, 40, 100);
            ejecutarPrueba("Escudo menor que el danio (queda danio real)", 100, 20, 50, 70);
            ejecutarPrueba("Escudo absorbe parte y el resto deja vida en cero", 30, 20, 50, 0);
            ejecutarPrueba("Escudo positivo con danio cero", 90, 25, 0, 90);
            ejecutarPrueba("Escudo positivo con danio negativo", 90, 25, -15, 90);

            // Casos limite sobre la vida y valores extremos
            ejecutarPrueba("Vida inicial en cero con ataque", 0, 0, 10, 0);
            ejecutarPrueba("Vida inicial en cero con escudo y ataque", 0, 50, 10, 0);
            ejecutarPrueba("Danio real igual exacto a la vida", 60, 10, 70, 0);
            ejecutarPrueba("Danio real uno menos que la vida", 60, 10, 69, 1);
            ejecutarPrueba("Danio real uno mas que la vida", 60, 10, 71, 0);
            ejecutarPrueba("Vida inicial negativa con ataque", -20, 0, 10, 0);

            // Resumen estadistico final
            mostrarResumen();
    }

    public static void ejecutarPrueba(String nombre, int vida, int escudo, int danio, int esperado) {
        totalPruebas++;
        int obtenido = CombateRPG.recibirAtaque(vida, escudo, danio);
        boolean fallo = (obtenido != esperado);

        if (fallo) {
            pruebasFallidas++;
        } else {
            pruebasPasadas++;
        }

        String estadoFallo = fallo ? "SI" : "NO";
        System.out.println("Prueba #" + totalPruebas + ": " + nombre);
        System.out.println("  Entradas -> vida=" + vida + ", escudo=" + escudo + ", danio=" + danio);
        System.out.println("  Esperado -> " + esperado);
        System.out.println("  Obtenido -> " + obtenido);
        System.out.println("  Ha fallado? -> " + estadoFallo);
        System.out.println("--------------------------------------------------");
        }

        public static void mostrarResumen() {
            double porcentajeExito = (totalPruebas > 0) ? (pruebasPasadas * 100.0 / totalPruebas) : 0.0;
            double porcentajeFallo = (totalPruebas > 0) ? (pruebasFallidas * 100.0 / totalPruebas) : 0.0;

            System.out.println("\n=== RESUMEN DE ESTADISTICAS ===");
            System.out.println("Total de pruebas ejecutadas : " + totalPruebas);
            System.out.println("Pruebas correctas (NO fallo) : " + pruebasPasadas + " (" + String.format("%.2f", porcentajeExito) + "%)");
            System.out.println("Pruebas fallidas (SI fallo)  : " + pruebasFallidas + " (" + String.format("%.2f", porcentajeFallo) + "%)");
        }
}
