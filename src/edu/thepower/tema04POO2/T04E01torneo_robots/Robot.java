package edu.thepower.tema04POO2.T04E01torneo_robots;


public class Robot {
    private String nombre;
    private int puntos;

    // Variable de clase: compartida por todas las instancias.
    private static int robotsCreados = 0;

    public Robot(String nombre) {
        this(nombre, 0);
    }

    public Robot(String nombre, int puntos) {
        if (nombre == null || nombre.isBlank()){
            nombre = "Robot";
        }
        if (puntos < 0){
            puntos = 0;
        }
        setNombre(nombre);
        setPuntos(puntos);
        robotsCreados++;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            this.nombre = nombre;
        }
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        if (puntos >= 0) {
            this.puntos = puntos;
        }
    }

    public boolean sumarPuntos(int puntosExtra) {
        boolean actualizado = false;
        if (puntosExtra >= 0) {
            puntos += puntosExtra;
            actualizado = true;
        }
        return actualizado;
    }

    public int calcularRendimiento(){
        return puntos;
    }

    // Metodo de clase: se llama Robot.getRobotsCreados().
    public static int getRobotsCreados() {
        return robotsCreados;
    }

    //Sobreescritura del método toString
    @Override
    public String toString(){
        return nombre + " | Puntos: " + puntos;
    }
}
