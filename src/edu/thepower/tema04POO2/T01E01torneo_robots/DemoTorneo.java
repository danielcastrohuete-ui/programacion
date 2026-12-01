package edu.thepower.tema04POO2.T01E01torneo_robots;

public class DemoTorneo {
    public static void main(String[] args) {
        TorneoRobots torneo = new TorneoRobots("Copa Maker", 3);
        torneo.registrarRobot("Atlas");
        torneo.registrarRobot("Beta");
        torneo.sumarPuntos("Atlas", 10);
        torneo.sumarPuntos("Atlas", 5);
        torneo.mostrarClasificacion();
        System.out.println("Ganador: " + torneo.obtenerGanador());
        System.out.println("Objetos Robot creados: " + Robot.getRobotsCreados());
    }
}
