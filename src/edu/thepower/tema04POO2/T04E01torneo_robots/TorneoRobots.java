package edu.thepower.tema04POO2.T04E01torneo_robots;


import java.sql.SQLOutput;

/** Gestiona los participantes mediante un array de objetos Robot. */
public class TorneoRobots {
    private String nombreTorneo;
    private final Robot[] robots; //hacemos el array de robots final para que no se pueda reasignar
    private int cantidad;

    public TorneoRobots(int capacidad) {
        this("Liga Robot", capacidad);
    }

    public TorneoRobots(String nombreTorneo, int capacidad) {
        if (capacidad <= 0) {
            capacidad = 4;
        }
        if (nombreTorneo == null || nombreTorneo.isBlank()){
            nombreTorneo = "Liga Robot";
        }
        setNombreTorneo(nombreTorneo);
        robots = new Robot[capacidad];
        cantidad = 0;
    }

    public String getNombreTorneo() {
        return nombreTorneo;
    }

    public void setNombreTorneo(String nombreTorneo) {
        if (nombreTorneo != null && !nombreTorneo.isBlank()){
            this.nombreTorneo = nombreTorneo;
        }
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getCapacidad() {
        return robots.length;
    }

    public int buscarRobot(String nombre) {
        int posicion = -1;
        for (int i = 0; i < cantidad && posicion == -1; i++) {
            if (robots[i].getNombre().equalsIgnoreCase(nombre)) {
                posicion = i;
            }
        }
        return posicion;
    }

    public boolean registrarRobot(String nombre) {
        boolean registrado = false;
        if (validarRegistro(nombre)){
            insertarRobot(new RobotGenerico(nombre));
            registrado = true;
        }
        return registrado;
    }

    public boolean registrarRobot(Robot robot){
        boolean registrado = false;
        if (validarRegistro(robot.getNombre())){
            insertarRobot(robot);
            registrado = true;
        }
        return registrado;

    }

    private boolean validarRegistro(String nombre){
        return (nombre != null && !nombre.isBlank() && cantidad < robots.length && buscarRobot(nombre) == -1);
    }

    private void insertarRobot(Robot robot){
        robots[cantidad++] = robot;
    }

    public boolean sumarPuntos(String nombre, int puntosExtra) {
        boolean sumados = false;
        int posicion = buscarRobot(nombre);
        if (posicion != -1) {
            sumados = robots[posicion].sumarPuntos(puntosExtra);
        }
        return sumados;
    }

    public int obtenerPuntos(String nombre) {
        int resultado = -1;
        int posicion = buscarRobot(nombre);
        if (posicion != -1) {
            resultado = robots[posicion].getPuntos();
        }
        return resultado;
    }

    public String obtenerGanador() {
        String ganador = null;
        if (cantidad > 0) {
            int mejor = 0;
            for (int i = 1; i < cantidad; i++) {
                if (robots[i].getPuntos() > robots[mejor].getPuntos()) {
                    mejor = i;
                }
            }
            ganador = robots[mejor].getNombre();
        }
        return ganador;
    }

    public void mostrarClasificacion() {
        System.out.println("Torneo: " + nombreTorneo);
        for (int i = 0; i < cantidad; i++) {
            System.out.println(robots[i].getNombre() + ": " + robots[i].getPuntos());
        }
    }

    public void mostrarRendimientos(){
        for (int i = 0; i < cantidad; i++){
            System.out.println("Nombre: " + robots[i].getNombre() + " | Rendimiento: " + robots[i].calcularRendimiento());

        }
    }

    public Robot mostrarMejorRendimiento(){
        Robot mejor = null;
        if (cantidad > 0) {
            mejor = robots[0];
            for (int i = 1; i < cantidad; i++) {
                if (robots[i].calcularRendimiento() > mejor.calcularRendimiento()) {
                    mejor = robots[i];
                }
            }
        }
        return mejor;
    }

    public void entrenarParticipantes(){
        for(int i = 0; i < cantidad; i++){
            if (robots[i]  instanceof Entrenable e){
                e.entrenar();
            }
        }
    }
}
