package edu.thepower.tema03metodos_arrays_clases;

public class T03E06_ArrayLenguajesProgramacion {
    public static void main(String[] args) {
        int mayor5 = 0;
        int empiezaConJ = 0;
        String[] lenguajes = {"Java", "Python", "Javascript", "C", "Kotlin", "PHP"};
        int masLargo = 0;
        for (int i = 0; i < lenguajes.length; i++) {
            if (lenguajes[i].length() > lenguajes[masLargo].length()) {
                masLargo = i;
            }
            if (lenguajes[i].length() > 5) {
                mayor5++;
            }
            if (lenguajes[i].startsWith("J")) {
                empiezaConJ++;
            }
            System.out.print(lenguajes[i] + " ");
        }
        System.out.println("\nEl lenguaje más largo es " + lenguajes[masLargo]);// \n sirve para hacer un salto de línea sin printf
        System.out.println("Hay " + mayor5 + " lenguajes con más de 5 letras");
        System.out.println("Hay " + empiezaConJ + " lenguajes que empiezan con J");
    }
}