package edu.thepower.tema04POO2.modificadores_acceso_P2;

import edu.thepower.tema04POO2.modificadores_acceso_P1.Padre;

public class HijaDistintoPaquete extends Padre {
    public void validarVisibilidad() {
        System.out.println("Atributo Público: " + atributoPublico);//OK
        System.out.println("Atributo Protected: " + atributoProtected);//OK
        //System.out.println("Atributo Paquete: " + atributoPaquete);//No OK
        //System.out.println("Atributo Privado: " + atributoPrivado);//No OK
        System.out.println("Atributo Privado: " + getAtributoPrivado());//OK
    }
}
