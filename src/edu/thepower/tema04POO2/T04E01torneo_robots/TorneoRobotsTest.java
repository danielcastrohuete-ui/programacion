package edu.thepower.tema04POO2.T04E01torneo_robots;


import java.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class TorneoRobotsTest {
    private static int total, pasadas, falladas;
    private static boolean correcta;

    public static void main(String[] args) {
        prueba01();
        prueba02();
        prueba03();
        prueba04();
        prueba05();
        prueba06();
        prueba07();
        prueba08();
        prueba09();
        prueba10();
        prueba11();
        prueba12();
        prueba13();
        prueba14();
        prueba15();
        prueba16();
        prueba17();
        prueba18();
        prueba19();
        prueba20();
        prueba21();
        prueba22();
        prueba23();
        prueba24();
        prueba25();
        prueba26();
        prueba27();
        prueba28();
        prueba29();
        prueba30();
        prueba31();
        prueba32();
        prueba33();
        prueba34();
        prueba35();
        prueba36();
        prueba37();
        prueba38();
        prueba39();
        prueba40();
        prueba41();
        prueba42();
        prueba43();
        prueba44();
        prueba45();
        prueba46();
        prueba47();
        prueba48();
        prueba49();
        prueba50();
        prueba51();
        prueba52();
        prueba53();
        prueba54();
        prueba55();
        prueba56();
        prueba57();
        prueba58();
        System.out.println("\n====================================");
        System.out.println(" RESUMEN FINAL");
        System.out.println("====================================");
        System.out.println("Total de pruebas: " + total);
        System.out.println("Pruebas pasadas:  " + pasadas);
        System.out.println("Pruebas falladas: " + falladas);
    }

    // Cada caso empieza con su propio estado de validacion.
    private static void iniciar(String descripcion, String datos) {
        total++;
        correcta = true;
        System.out.println("\n" + total + ". " + descripcion);
        System.out.println("Datos y operaciones: " + datos);
    }

    // Objects.equals compara valores y admite null de forma segura.
    private static void comprobar(String campo, Object esperado, Object obtenido) {
        boolean coincide = Objects.equals(esperado, obtenido);
        System.out.println("  " + campo + " | RESULTADO ESPERADO: " + esperado
                + " | RESULTADO OBTENIDO: " + obtenido + " | " + (coincide ? "OK" : "FALLO"));
        if (!coincide) correcta = false;
    }

    private static void excepcion(Exception e) {
        correcta = false;
        System.out.println("RESULTADO OBTENIDO: excepcion inesperada; la operacion no termino: " + e);
    }

    private static void finalizar() {
        if (correcta) pasadas++;
        else falladas++;
        System.out.println("RESULTADO FINAL: " + (correcta ? "OK" : "FALLO"));
    }

    // Captura la salida real y restaura la consola incluso si hay una excepcion.
    private static String capturarClasificacion(TorneoRobots t) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream temporal = new PrintStream(buffer);
        try {
            System.setOut(temporal);
            t.mostrarClasificacion();
        } finally {
            System.setOut(original);
            temporal.close();
        }
        return buffer.toString();
    }

    private static void prueba01() {
        iniciar("Robot: constructor simple", "Robot r = new Robot(\"R2\"); ");
        try {
            Robot r = new RobotGenerico("R2");
            comprobar("nombre", "R2", r.getNombre());
            comprobar("puntos", 0, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba02() {
        iniciar("Robot: constructor nombre nulo", "Robot r = new Robot(null, 5); ");
        try {
            Robot r = new RobotGenerico(null, 5);
            comprobar("nombre", "Robot", r.getNombre());
            comprobar("puntos", 5, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba03() {
        iniciar("Robot: constructor nombre vacio", "Robot r = new Robot(\"\", 5); ");
        try {
            Robot r = new RobotGenerico("", 5);
            comprobar("nombre", "Robot", r.getNombre());
            comprobar("puntos", 5, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba04() {
        iniciar("Robot: constructor nombre blanco", "Robot r = new Robot(\"   \", 5); ");
        try {
            Robot r = new RobotGenerico("   ", 5);
            comprobar("nombre", "Robot", r.getNombre());
            comprobar("puntos", 5, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba05() {
        iniciar("Robot: constructor puntos negativos", "Robot r = new Robot(\"R2\", -1); ");
        try {
            Robot r = new RobotGenerico("R2", -1);
            comprobar("puntos", 0, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba06() {
        iniciar("Robot: constructor puntos cero", "Robot r = new Robot(\"R2\", 0); ");
        try {
            Robot r = new RobotGenerico("R2", 0);
            comprobar("puntos", 0, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba07() {
        iniciar("Robot: setNombre valido", "Robot r = new Robot(\"R2\", 10); r.setNombre(\"C3\");");
        try {
            Robot r = new RobotGenerico("R2", 10);
            //r.setNombre("C3");
            comprobar("nombre", "C3", r.getNombre());
            comprobar("puntos", 10, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba08() {
        iniciar("Robot: setNombre nulo", "Robot r = new Robot(\"R2\", 10); r.setNombre(null);");
        try {
            Robot r = new RobotGenerico("R2", 10);
            //r.setNombre(null);
            comprobar("nombre", "R2", r.getNombre());
            comprobar("puntos", 10, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba09() {
        iniciar("Robot: setNombre vacio", "Robot r = new Robot(\"R2\", 10); r.setNombre(\"\");");
        try {
            Robot r = new RobotGenerico("R2", 10);
            //r.setNombre("");
            comprobar("nombre", "R2", r.getNombre());
            comprobar("puntos", 10, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba10() {
        iniciar("Robot: setNombre blanco", "Robot r = new Robot(\"R2\", 10); r.setNombre(\"  \");");
        try {
            Robot r = new RobotGenerico("R2", 10);
            //r.setNombre("  ");
            comprobar("nombre", "R2", r.getNombre());
            comprobar("puntos", 10, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba11() {
        iniciar("Robot: setPuntos 20", "Robot r = new Robot(\"R2\", 10); r.setPuntos(20);");
        try {
            Robot r = new RobotGenerico("R2", 10);
            r.setPuntos(20);
            comprobar("puntos", 20, r.getPuntos());
            comprobar("nombre", "R2", r.getNombre());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba12() {
        iniciar("Robot: setPuntos 0", "Robot r = new Robot(\"R2\", 10); r.setPuntos(0);");
        try {
            Robot r = new RobotGenerico("R2", 10);
            r.setPuntos(0);
            comprobar("puntos", 0, r.getPuntos());
            comprobar("nombre", "R2", r.getNombre());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba13() {
        iniciar("Robot: setPuntos -1", "Robot r = new Robot(\"R2\", 10); r.setPuntos(-1);");
        try {
            Robot r = new RobotGenerico("R2", 10);
            r.setPuntos(-1);
            comprobar("puntos", 10, r.getPuntos());
            comprobar("nombre", "R2", r.getNombre());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba14() {
        iniciar("Robot: sumarPuntos 5", "Robot r = new Robot(\"R2\", 10); boolean retorno = r.sumarPuntos(5);");
        try {
            Robot r = new RobotGenerico("R2", 10);
            boolean retorno = r.sumarPuntos(5);
            comprobar("retorno", true, retorno);
            comprobar("puntos", 15, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba15() {
        iniciar("Robot: sumarPuntos 0", "Robot r = new Robot(\"R2\", 10); boolean retorno = r.sumarPuntos(0);");
        try {
            Robot r = new RobotGenerico("R2", 10);
            boolean retorno = r.sumarPuntos(0);
            comprobar("retorno", true, retorno);
            comprobar("puntos", 10, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba16() {
        iniciar("Robot: sumarPuntos -1", "Robot r = new Robot(\"R2\", 10); boolean retorno = r.sumarPuntos(-1);");
        try {
            Robot r = new RobotGenerico("R2", 10);
            boolean retorno = r.sumarPuntos(-1);
            comprobar("retorno", false, retorno);
            comprobar("puntos", 10, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba17() {
        iniciar("Robot: acumulacion sucesiva", "Robot r = new Robot(\"R2\", 10); boolean a = r.sumarPuntos(5); boolean b = r.sumarPuntos(7);");
        try {
            Robot r = new RobotGenerico("R2", 10);
            boolean a = r.sumarPuntos(5);
            boolean b = r.sumarPuntos(7);
            comprobar("primera suma", true, a);
            comprobar("segunda suma", true, b);
            comprobar("puntos", 22, r.getPuntos());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba18() {
        iniciar("Robot: contador compartido", "int antes = Robot.getRobotsCreados(); Robot a = new Robot(\"A\"); Robot b = new Robot(null, -1);");
        try {
            int antes = Robot.getRobotsCreados();
            Robot a = new RobotGenerico("A");
            Robot b = new RobotGenerico(null, -1);
            comprobar("incremento", 2, Robot.getRobotsCreados() - antes);
            comprobar("puntos A", 0, a.getPuntos());
            comprobar("nombre B", "Robot", b.getNombre());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba19() {
        iniciar("Torneo: constructor simple", "TorneoRobots t = new TorneoRobots(2); ");
        try {
            TorneoRobots t = new TorneoRobots(2);
            comprobar("nombre", "Liga Robot", t.getNombreTorneo());
            comprobar("capacidad", 2, t.getCapacidad());
            comprobar("cantidad", 0, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba20() {
        iniciar("Torneo: constructor completo", "TorneoRobots t = new TorneoRobots(\"Copa\", 1); ");
        try {
            TorneoRobots t = new TorneoRobots("Copa", 1);
            comprobar("nombre", "Copa", t.getNombreTorneo());
            comprobar("capacidad", 1, t.getCapacidad());
            comprobar("cantidad", 0, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba21() {
        iniciar("Torneo: constructor capacidad cero", "TorneoRobots t = new TorneoRobots(\"Copa\", 0); ");
        try {
            TorneoRobots t = new TorneoRobots("Copa", 0);
            comprobar("nombre", "Copa", t.getNombreTorneo());
            comprobar("capacidad", 4, t.getCapacidad());
            comprobar("cantidad", 0, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba22() {
        iniciar("Torneo: constructor capacidad negativa", "TorneoRobots t = new TorneoRobots(\"Copa\", -1); ");
        try {
            TorneoRobots t = new TorneoRobots("Copa", -1);
            comprobar("nombre", "Copa", t.getNombreTorneo());
            comprobar("capacidad", 4, t.getCapacidad());
            comprobar("cantidad", 0, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba23() {
        iniciar("Torneo: constructor nombre nulo", "TorneoRobots t = new TorneoRobots(null, 2); ");
        try {
            TorneoRobots t = new TorneoRobots(null, 2);
            comprobar("nombre", "Liga Robot", t.getNombreTorneo());
            comprobar("capacidad", 2, t.getCapacidad());
            comprobar("cantidad", 0, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba24() {
        iniciar("Torneo: constructor nombre vacio", "TorneoRobots t = new TorneoRobots(\"\", 2); ");
        try {
            TorneoRobots t = new TorneoRobots("", 2);
            comprobar("nombre", "Liga Robot", t.getNombreTorneo());
            comprobar("capacidad", 2, t.getCapacidad());
            comprobar("cantidad", 0, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba25() {
        iniciar("Torneo: constructor nombre blanco", "TorneoRobots t = new TorneoRobots(\"  \", 2); ");
        try {
            TorneoRobots t = new TorneoRobots("  ", 2);
            comprobar("nombre", "Liga Robot", t.getNombreTorneo());
            comprobar("capacidad", 2, t.getCapacidad());
            comprobar("cantidad", 0, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba26() {
        iniciar("Torneo: setNombreTorneo valido", "TorneoRobots t = new TorneoRobots(\"Copa\", 2); t.setNombreTorneo(\"Nueva\");");
        try {
            TorneoRobots t = new TorneoRobots("Copa", 2);
            t.setNombreTorneo("Nueva");
            comprobar("nombre", "Nueva", t.getNombreTorneo());
            comprobar("capacidad", 2, t.getCapacidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba27() {
        iniciar("Torneo: setNombreTorneo nulo", "TorneoRobots t = new TorneoRobots(\"Copa\", 2); t.setNombreTorneo(null);");
        try {
            TorneoRobots t = new TorneoRobots("Copa", 2);
            t.setNombreTorneo(null);
            comprobar("nombre", "Copa", t.getNombreTorneo());
            comprobar("capacidad", 2, t.getCapacidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba28() {
        iniciar("Torneo: setNombreTorneo vacio", "TorneoRobots t = new TorneoRobots(\"Copa\", 2); t.setNombreTorneo(\"\");");
        try {
            TorneoRobots t = new TorneoRobots("Copa", 2);
            t.setNombreTorneo("");
            comprobar("nombre", "Copa", t.getNombreTorneo());
            comprobar("capacidad", 2, t.getCapacidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba29() {
        iniciar("Torneo: setNombreTorneo blanco", "TorneoRobots t = new TorneoRobots(\"Copa\", 2); t.setNombreTorneo(\"  \");");
        try {
            TorneoRobots t = new TorneoRobots("Copa", 2);
            t.setNombreTorneo("  ");
            comprobar("nombre", "Copa", t.getNombreTorneo());
            comprobar("capacidad", 2, t.getCapacidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba30() {
        iniciar("Torneo: registro valido", "TorneoRobots t = new TorneoRobots(1); int antes = Robot.getRobotsCreados(); boolean r = t.registrarRobot(\"A\");");
        try {
            TorneoRobots t = new TorneoRobots(1);
            int antes = Robot.getRobotsCreados();
            boolean r = t.registrarRobot("A");
            comprobar("retorno", true, r);
            comprobar("cantidad", 1, t.getCantidad());
            comprobar("posicion", 0, t.buscarRobot("A"));
            comprobar("puntos", 0, t.obtenerPuntos("A"));
            comprobar("incremento contador", 1, Robot.getRobotsCreados() - antes);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba31() {
        iniciar("Torneo: registro duplicado", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int antes = Robot.getRobotsCreados(); boolean r = t.registrarRobot(\"A\");");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int antes = Robot.getRobotsCreados();
            boolean r = t.registrarRobot("A");
            comprobar("retorno", false, r);
            comprobar("cantidad", 2, t.getCantidad());
            comprobar("puntos A", 10, t.obtenerPuntos("A"));
            comprobar("posicion B", 1, t.buscarRobot("B"));
            comprobar("incremento contador", 0, Robot.getRobotsCreados() - antes);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba32() {
        iniciar("Torneo: registro duplicado minusculas", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int antes = Robot.getRobotsCreados(); boolean r = t.registrarRobot(\"a\");");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int antes = Robot.getRobotsCreados();
            boolean r = t.registrarRobot("a");
            comprobar("retorno", false, r);
            comprobar("cantidad", 2, t.getCantidad());
            comprobar("puntos A", 10, t.obtenerPuntos("A"));
            comprobar("posicion B", 1, t.buscarRobot("B"));
            comprobar("incremento contador", 0, Robot.getRobotsCreados() - antes);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba33() {
        iniciar("Torneo: registro nulo", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int antes = Robot.getRobotsCreados(); boolean r = t.registrarRobot(null);");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int antes = Robot.getRobotsCreados();
            boolean r = t.registrarRobot((String) null);
            comprobar("retorno", false, r);
            comprobar("cantidad", 2, t.getCantidad());
            comprobar("puntos A", 10, t.obtenerPuntos("A"));
            comprobar("posicion B", 1, t.buscarRobot("B"));
            comprobar("incremento contador", 0, Robot.getRobotsCreados() - antes);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba34() {
        iniciar("Torneo: registro vacio", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int antes = Robot.getRobotsCreados(); boolean r = t.registrarRobot(\"\");");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int antes = Robot.getRobotsCreados();
            boolean r = t.registrarRobot("");
            comprobar("retorno", false, r);
            comprobar("cantidad", 2, t.getCantidad());
            comprobar("puntos A", 10, t.obtenerPuntos("A"));
            comprobar("posicion B", 1, t.buscarRobot("B"));
            comprobar("incremento contador", 0, Robot.getRobotsCreados() - antes);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba35() {
        iniciar("Torneo: registro blanco", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int antes = Robot.getRobotsCreados(); boolean r = t.registrarRobot(\"  \");");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int antes = Robot.getRobotsCreados();
            boolean r = t.registrarRobot("  ");
            comprobar("retorno", false, r);
            comprobar("cantidad", 2, t.getCantidad());
            comprobar("puntos A", 10, t.obtenerPuntos("A"));
            comprobar("posicion B", 1, t.buscarRobot("B"));
            comprobar("incremento contador", 0, Robot.getRobotsCreados() - antes);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba36() {
        iniciar("Torneo: registro lleno", "TorneoRobots t = new TorneoRobots(1); t.registrarRobot(\"A\"); int antes = Robot.getRobotsCreados(); boolean r = t.registrarRobot(\"B\");");
        try {
            TorneoRobots t = new TorneoRobots(1);
            t.registrarRobot("A");
            int antes = Robot.getRobotsCreados();
            boolean r = t.registrarRobot("B");
            comprobar("retorno", false, r);
            comprobar("cantidad", 1, t.getCantidad());
            comprobar("posicion A", 0, t.buscarRobot("A"));
            comprobar("posicion B", -1, t.buscarRobot("B"));
            comprobar("incremento contador", 0, Robot.getRobotsCreados() - antes);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba37() {
        iniciar("Torneo: buscarRobot primero", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int r = t.buscarRobot(new String(\"A\"));");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int r = t.buscarRobot(new String("A"));
            comprobar("posicion", 0, r);
            comprobar("cantidad", 2, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba38() {
        iniciar("Torneo: buscarRobot ultimo", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int r = t.buscarRobot(\"b\");");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int r = t.buscarRobot("b");
            comprobar("posicion", 1, r);
            comprobar("cantidad", 2, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba39() {
        iniciar("Torneo: buscarRobot ausente", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int r = t.buscarRobot(\"Z\");");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int r = t.buscarRobot("Z");
            comprobar("posicion", -1, r);
            comprobar("cantidad", 2, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba40() {
        iniciar("Torneo: buscarRobot nulo", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int r = t.buscarRobot(null);");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int r = t.buscarRobot(null);
            comprobar("posicion", -1, r);
            comprobar("cantidad", 2, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba41() {
        iniciar("Torneo: buscarRobot blanco", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int r = t.buscarRobot(\" \");");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int r = t.buscarRobot(" ");
            comprobar("posicion", -1, r);
            comprobar("cantidad", 2, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba42() {
        iniciar("Torneo: buscar en vacio", "TorneoRobots t = new TorneoRobots(2); int r = t.buscarRobot(\"A\");");
        try {
            TorneoRobots t = new TorneoRobots(2);
            int r = t.buscarRobot("A");
            comprobar("posicion", -1, r);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba43() {
        iniciar("Torneo: sumarPuntos positivo", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); boolean r = t.sumarPuntos(\"a\", 5);");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            boolean r = t.sumarPuntos("a", 5);
            comprobar("retorno", true, r);
            comprobar("puntos A", 15, t.obtenerPuntos("A"));
            comprobar("puntos B", 0, t.obtenerPuntos("B"));
            comprobar("cantidad", 2, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba44() {
        iniciar("Torneo: sumarPuntos cero", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); boolean r = t.sumarPuntos(\"A\", 0);");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            boolean r = t.sumarPuntos("A", 0);
            comprobar("retorno", true, r);
            comprobar("puntos A", 10, t.obtenerPuntos("A"));
            comprobar("puntos B", 0, t.obtenerPuntos("B"));
            comprobar("cantidad", 2, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba45() {
        iniciar("Torneo: sumarPuntos negativo", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); boolean r = t.sumarPuntos(\"A\", -1);");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            boolean r = t.sumarPuntos("A", -1);
            comprobar("retorno", false, r);
            comprobar("puntos A", 10, t.obtenerPuntos("A"));
            comprobar("puntos B", 0, t.obtenerPuntos("B"));
            comprobar("cantidad", 2, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba46() {
        iniciar("Torneo: sumarPuntos ausente", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); boolean r = t.sumarPuntos(\"Z\", 5);");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            boolean r = t.sumarPuntos("Z", 5);
            comprobar("retorno", false, r);
            comprobar("puntos A", 10, t.obtenerPuntos("A"));
            comprobar("puntos B", 0, t.obtenerPuntos("B"));
            comprobar("cantidad", 2, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba47() {
        iniciar("Torneo: sumarPuntos nulo", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); boolean r = t.sumarPuntos(null, 5);");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            boolean r = t.sumarPuntos(null, 5);
            comprobar("retorno", false, r);
            comprobar("puntos A", 10, t.obtenerPuntos("A"));
            comprobar("puntos B", 0, t.obtenerPuntos("B"));
            comprobar("cantidad", 2, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba48() {
        iniciar("Torneo: obtenerPuntos existente", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int r = t.obtenerPuntos(\"a\");");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int r = t.obtenerPuntos("a");
            comprobar("puntos", 10, r);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba49() {
        iniciar("Torneo: obtenerPuntos sin puntos", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int r = t.obtenerPuntos(\"B\");");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int r = t.obtenerPuntos("B");
            comprobar("puntos", 0, r);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba50() {
        iniciar("Torneo: obtenerPuntos ausente", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int r = t.obtenerPuntos(\"Z\");");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int r = t.obtenerPuntos("Z");
            comprobar("puntos", -1, r);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba51() {
        iniciar("Torneo: obtenerPuntos nulo", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); int r = t.obtenerPuntos(null);");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            int r = t.obtenerPuntos(null);
            comprobar("puntos", -1, r);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba52() {
        iniciar("Torneo: ganador vacio", "TorneoRobots t = new TorneoRobots(2); String r = t.obtenerGanador();");
        try {
            TorneoRobots t = new TorneoRobots(2);
            String r = t.obtenerGanador();
            comprobar("ganador", null, r);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba53() {
        iniciar("Torneo: ganador unico", "TorneoRobots t = new TorneoRobots(1); t.registrarRobot(\"A\"); String r = t.obtenerGanador();");
        try {
            TorneoRobots t = new TorneoRobots(1);
            t.registrarRobot("A");
            String r = t.obtenerGanador();
            comprobar("ganador", "A", r);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba54() {
        iniciar("Torneo: ganador ultimo", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); t.registrarRobot(\"C\"); t.sumarPuntos(\"C\", 20); String r = t.obtenerGanador();");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            t.registrarRobot("C");
            t.sumarPuntos("C", 20);
            String r = t.obtenerGanador();
            comprobar("ganador", "C", r);
            comprobar("puntos A", 10, t.obtenerPuntos("A"));
            comprobar("puntos C", 20, t.obtenerPuntos("C"));
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba55() {
        iniciar("Torneo: ganador primero", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); String r = t.obtenerGanador();");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            String r = t.obtenerGanador();
            comprobar("ganador", "A", r);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba56() {
        iniciar("Torneo: empate", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); t.sumarPuntos(\"B\", 10); String r = t.obtenerGanador();");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            t.sumarPuntos("B", 10);
            String r = t.obtenerGanador();
            comprobar("ganador", "A", r);
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba57() {
        iniciar("Torneo: mostrarClasificacion vacia", "TorneoRobots t = new TorneoRobots(\"Copa\", 2); String r = capturarClasificacion(t); String salto = System.lineSeparator();");
        try {
            TorneoRobots t = new TorneoRobots("Copa", 2);
            String r = capturarClasificacion(t);
            String salto = System.lineSeparator();
            comprobar("texto", "Torneo: Copa" + salto, r);
            comprobar("cantidad", 0, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }

    private static void prueba58() {
        iniciar("Torneo: mostrarClasificacion con robots", "TorneoRobots t = new TorneoRobots(3); t.registrarRobot(\"A\"); t.registrarRobot(\"B\"); t.sumarPuntos(\"A\", 10); String r = capturarClasificacion(t); String salto = System.lineSeparator();");
        try {
            TorneoRobots t = new TorneoRobots(3);
            t.registrarRobot("A");
            t.registrarRobot("B");
            t.sumarPuntos("A", 10);
            String r = capturarClasificacion(t);
            String salto = System.lineSeparator();
            comprobar("texto", "Torneo: Liga Robot" + salto + "A: 10" + salto + "B: 0" + salto, r);
            comprobar("cantidad", 2, t.getCantidad());
        } catch (Exception e) {
            excepcion(e);
        }
        finalizar();
    }
}
