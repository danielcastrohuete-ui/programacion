package edu.thepower.tema04POO2.T04E01torneo_robots;

public final class RobotGenerico extends Robot{

    public RobotGenerico(String nombre) {
        this(nombre, 0);
    }
    public RobotGenerico(String nombre, int puntos) {
        super(nombre, puntos);
    }

    @Override
    public int calcularRendimiento(){
        return getPuntos();
    }
}
