package edu.thepower.tema04POO2.T04E01torneo_robots;

import java.sql.SQLOutput;

public class DemoTorneo {
    public static void main(String[] args) {
        TorneoRobots torneo = new TorneoRobots("Copa Maker", 10);
        torneo.registrarRobot("Atlas");
        torneo.registrarRobot("Beta");
        RobotVelocidad robotVelocidad = new RobotVelocidad("Fast&Furious", 180);
        RobotFuerza robotFuerza = new RobotFuerza("Flash", 200);
        RobotPrecision robotPrecision = new RobotPrecision("Roberto", 355);
        torneo.registrarRobot(robotFuerza);
        torneo.registrarRobot(robotPrecision);
        torneo.registrarRobot(robotVelocidad);
        torneo.sumarPuntos("Atlas", 10);
        torneo.sumarPuntos("Atlas", 5);
        torneo.sumarPuntos("Flash", 222);
        torneo.sumarPuntos("Fast&Furious", 310);
        System.out.println("Puntos de Flash: " + robotFuerza.getPuntos());
        System.out.println("Fuerza de Flash: " + robotFuerza.getFuerza());
        torneo.mostrarClasificacion();
        System.out.println("Ganador: " + torneo.obtenerGanador());
        System.out.println("Objetos Robot creados: " + Robot.getRobotsCreados());

        System.out.println("***Pruebas calcula rendimiento***");
        System.out.println("Robot: " + robotVelocidad.getNombre());
        System.out.println("Puntos: " + robotVelocidad.getPuntos());
        System.out.println("Rendimiento: " + robotVelocidad.calcularRendimiento());

        System.out.println("Robot: " + robotPrecision.getNombre());
        System.out.println("Puntos: " + robotPrecision.getPuntos());
        System.out.println("Rendimiento: " + robotPrecision.calcularRendimiento());

        System.out.println("Robot: " + robotFuerza.getNombre());
        System.out.println("Puntos: " + robotFuerza.getPuntos());
        System.out.println("Rendimiento: " + robotFuerza.calcularRendimiento());

        System.out.println(robotVelocidad);

        torneo.mostrarRendimientos();
        System.out.println(torneo.mostrarMejorRendimiento());

        //Prueba de interfaces. Tres referencias de tipos distintos apuntando a un mismo objeto
        RobotVelocidad rv = new RobotVelocidad("Paquito", 100);
        Robot r = rv;
        Entrenable e = rv;
        System.out.println(rv);
        System.out.println(r);
        System.out.println(e);

        //Creamos un array de entrenables

        System.out.println("***Robots entrenables***");

        Entrenable[] entrenables = new Entrenable[3];
        entrenables[0] = new RobotPrecision("Carlos", 100);
        entrenables[1] = rv;
        entrenables[2] = new RobotPrecision("Pedro", 100);

        for (Entrenable ent : entrenables){
            System.out.println(ent);
            if (ent instanceof RobotVelocidad v){
                System.out.println("Velocidad " + v.getVelocidad());
            }
        }

        //Entrenar los robots
        System.out.println("***Entrenamiento***");

        TorneoRobots entrenamiento = new TorneoRobots(3);
        entrenamiento.registrarRobot((Robot) entrenables[0]);
        entrenamiento.registrarRobot((Robot) entrenables[2]);
        entrenamiento.registrarRobot(new RobotFuerza("Pablo", 200));
        System.out.println((RobotPrecision) entrenables[0].getPrecision());
        entrenamiento.entrenarParticipantes();
    }
}
