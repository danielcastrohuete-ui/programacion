package edu.thepower.tema04POO2.T04E01torneo_robots;

public class RobotVelocidad extends Robot{
    private int velocidad;

    public RobotVelocidad(String nombre, int velocidad) {
        super(nombre);
        if (velocidad <= 0){
            velocidad = 1;
        }
        this.velocidad = velocidad;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        if (velocidad > 0){
            this.velocidad = velocidad;
        }
    }

    @Override
    public int calcularRendimiento (){
        return getPuntos() + 2 * velocidad;
    }

    @Override
    public String toString(){
        return super.toString() + " | Velocidad: " + velocidad + " | Rendimiento: " + calcularRendimiento();
    }
}
