package edu.thepower.tema04POO2.modificadores_acceso_P2;

import edu.thepower.tema04POO2.modificadores_acceso_P1.Padre;

public class NoHijaDistintoPaquete{
    public void validarVisibilidad() {
        Padre padre = new Padre();
        /*
        System.out.println("Atributo Público: " + atributoPublico);//OK
        System.out.println("Atributo Protected: " + atributoProtected);//OK
        System.out.println("Atributo Paquete: " + atributoPaquete);//OK
        //System.out.println("Atributo Privado: " + atributoPrivado);//No OK
        System.out.println("Atributo Privado: " + getAtributoPrivado());//OK
         */
        System.out.println("Atributo Público: " + padre.atributoPublico);//OK
        //System.out.println("Atributo Protected: " + padre.atributoProtected);//No OK
        //System.out.println("Atributo Paquete: " + padre.atributoPaquete);//No OK
        //System.out.println("Atributo Privado: " + padre.atributoPrivado);//No OK
        System.out.println("Atributo Privado: " + padre.getAtributoPrivado());//OK
    }
}
