package edu.thepower.tema04POO2.T01E01torneo_robots;


/** Gestiona los participantes mediante un array de objetos Robot. */
public class TorneoRobots {
    private String nombreTorneo;
    private Robot[] robots;
    private int cantidad;

    public TorneoRobots(int capacidad) {
        this("Liga Robot", capacidad);
    }

    public TorneoRobots(String nombreTorneo, int capacidad) {
        if (capacidad <= 0) {
            capacidad = 4;
        }
        setNombreTorneo(nombreTorneo);
        robots = new Robot[capacidad];
        cantidad = 0;
    }

    public String getNombreTorneo() {
        return nombreTorneo;
    }

    public void setNombreTorneo(String nombreTorneo) {
        if (nombreTorneo == null || nombreTorneo.isBlank()){
            nombreTorneo = "Liga Robot";
        }
        this.nombreTorneo = nombreTorneo;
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
            if (robots[i].getNombre() == nombre) {
                posicion = i;
            }
        }
        return posicion;
    }

    public boolean registrarRobot(String nombre) {
        boolean registrado = false;
        if (nombre != null && !nombre.isBlank()) {
            if (cantidad <= robots.length && buscarRobot(nombre) == -1) {
                robots[cantidad] = new Robot(nombre);
                cantidad++;
                registrado = true;
            }
        }
        return registrado;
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
                if (robots[i].getPuntos() < robots[mejor].getPuntos()) {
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
}
