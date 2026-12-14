package edu.thepower.tema04POO2.T04E01torneo_robots;

public class RobotPrecision extends Robot implements Entrenable{
    private int precision;
    private int entrenamientos;

    public RobotPrecision(String nombre, int precision) {
        super(nombre);
        if (precision <= 0){
            precision = 1;
        }
        this.precision = precision;
    }

    public int getPrecision() {
        return precision;
    }

    public void setPrecision(int precision) {
        if (precision > 0){
            this.precision = precision;
        }
    }

    @Override
    public int calcularRendimiento(){
        return getPuntos() + 3 * precision;
    }

    @Override
    public String toString(){
        return super.toString() + " | Precisión: " + precision + " | Rendimiento: " + calcularRendimiento();
    }

    @Override
    public void entrenar() {
        precision++;
        entrenamientos++;
    }

    @Override
    public int getSesionesEntrenamiento() {
        return entrenamientos;
    }
}
