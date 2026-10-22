package edu.thepower.tema01variablesyoperadores;

public class T01E02_IdentificadorEdad {
   public static void main(String[] args) {
        byte edad = 20;
        boolean mayorEdad = edad >= 18;
        boolean mayor30 = edad > 30;
        boolean entre18y29 = edad >= 18 && edad < 30;
       System.out.println("¿Es mayor de edad? " + mayorEdad);
       System.out.println("¿Tiene más de 30 años? " + mayor30);
       System.out.println("¿Tiene entre 18 y 29 años? " + entre18y29);
    }
}
