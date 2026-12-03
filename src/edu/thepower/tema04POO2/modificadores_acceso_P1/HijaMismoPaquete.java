package edu.thepower.tema04POO2.modificadores_acceso_P1;

public class HijaMismoPaquete extends Padre{
    public void validarVisibilidad() {
        System.out.println("Atributo Público: " + atributoPublico);//OK
        System.out.println("Atributo Protected: " + atributoProtected);//OK
        System.out.println("Atributo Paquete: " + atributoPaquete);//OK
        //System.out.println("Atributo Privado: " + atributoPrivado);//No OK
        System.out.println("Atributo Privado: " + getAtributoPrivado());//OK
    }
}
