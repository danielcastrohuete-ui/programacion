package edu.thepower.tema04POO2.T04E01torneo_robots;

public class DemoInstanceOf {
    static void main(String[] args) {
        Robot[] robots = new Robot[3];

        robots[0] = new RobotVelocidad("JC", 300);
        robots[1] = new RobotFuerza("Strong", 100);
        robots[2] = new RobotPrecision("Preciso", 150);

        //si es un robot velocidad -> velocidad = 1 / si es un robot fuerza -> fuerza = 1 / si es un robot precision -> precision = 1
        for (Robot r : robots){

            /*
            if (r instanceof RobotVelocidad){
                ((RobotVelocidad)r).setVelocidad(1);
            }else if (r instanceof RobotFuerza){
                ((RobotFuerza)r).setFuerza(1);
            }else if (r instanceof RobotPrecision){
                ((RobotPrecision)r).setPrecision(1);
            }
            */

            //Uso de pattern matching en lugar de cast
            /*
            if (r instanceof RobotVelocidad rv){
                rv.setVelocidad(1);
            }else if (r instanceof RobotFuerza rf){
                rf.setFuerza(1);
            }else if (r instanceof RobotPrecision rp){
                rp.setPrecision(1);
            }
            */

            //Uso de switch + pattern matching
            switch (r){
                case RobotVelocidad rv -> rv.setVelocidad(1);
                case RobotFuerza rf -> rf.setFuerza(1);
                case RobotPrecision rp -> rp.setPrecision(1);
                default -> {}
            }
            System.out.println(r);
        }
    }
}
