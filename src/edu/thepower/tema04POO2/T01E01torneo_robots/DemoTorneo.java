package edu.thepower.tema04POO2.T01E01torneo_robots;

public class DemoTorneo {
    public static void main(String[] args) {
        TorneoRobots torneo = new TorneoRobots("Copa Maker", 5);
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
    }
}
