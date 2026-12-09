package edu.thepower.tema04POO2.T04E01torneo_robots;

public class RobotFuerza extends Robot{
    private int fuerza;

    public RobotFuerza(String nombre, int fuerza) {
        super(nombre);
        if (this.fuerza <= 0){
            fuerza = 1;
        }
        this.fuerza = fuerza;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        if (fuerza > 0){
            this.fuerza = fuerza;
        }
    }

    @Override
    public int calcularRendimiento(){
        return getPuntos() + fuerza;
    }

    @Override
    public String toString(){
        return super.toString() + " | Fuerza: " + fuerza + " | Rendimiento: " + calcularRendimiento();
    }
}
