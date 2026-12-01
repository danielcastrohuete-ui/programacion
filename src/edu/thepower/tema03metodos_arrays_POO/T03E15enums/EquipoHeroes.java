package edu.thepower.tema03metodos_arrays_POO.T03E15enums;


public class EquipoHeroes {
    public static void curar(Heroe personaje) {
        if (personaje != null) {
            personaje.vida += 20;
        }
    }
    /*
    public static void sustituir(Heroe personaje) {
        personaje = new Heroe("Mago", 100);
    }
     */


    public static void sustituir(Heroe[] equipo, Heroe heroe, int posicion) {
        if (equipo != null && equipo.length > 0
                && posicion >= 0 && posicion < equipo.length
                && heroe != null && equipo[posicion] != null) {
            equipo[posicion] = heroe;
        }
    }

    public static void prepararEquipo(Heroe[] equipo) {
        if (equipo != null && equipo.length > 0) {
            curar(equipo[0]);
            sustituir(equipo, new Heroe("JH", 100, TipoHeroe.MAGO), 0);
        }
    }

    public static int[] contador(Heroe[] equipo) {
        TipoHeroe[] tipos = TipoHeroe.values();
        int[] contador = new int[tipos.length];
        if (equipo == null) {
            return contador;
        }
        for (Heroe heroe : equipo) {
            if (heroe != null && heroe.tipo != null) {
                contador[heroe.tipo.ordinal()]++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        Heroe[] equipo = new Heroe[4];
        equipo[0] = new Heroe("Thor", 50, TipoHeroe.GUERRERO);
        equipo[1] = new Heroe("Daniel", 80, TipoHeroe.MAGO);
        equipo[2] = new Heroe("JH", 100, TipoHeroe.ARQUERO);
        equipo[3] = new Heroe("Yupi", 60, TipoHeroe.SANADOR);
        for (Heroe heroe : equipo) {
            System.out.println("Nombre: " + heroe.nombre + " Vida: " + heroe.vida + " Tipo: " + heroe.tipo);
        }
        int[] contador = contador(equipo);
        for (int contadores: contador){
            System.out.print(contadores + " ");
        }
        TipoHeroe[] tipoHeroe = TipoHeroe.values();
        int guerrero = 0;
        int mago = 0;
        int arquero = 0;
        int sanador = 0;
        for (Heroe cuenta : equipo) {
            switch (cuenta.tipo) {
                case MAGO:
                    mago++;
                    break;
                case ARQUERO:
                    arquero++;
                    break;
                case SANADOR:
                    sanador++;
                    break;
                case GUERRERO:
                    guerrero++;
                    break;
            }
        }
        for (TipoHeroe p : tipoHeroe) {
            int cantidad = switch (p) {
                case MAGO -> mago;
                case ARQUERO -> arquero;
                case SANADOR -> sanador;
                case GUERRERO -> guerrero;
            };
            System.out.print(cantidad);
        }
    }
}