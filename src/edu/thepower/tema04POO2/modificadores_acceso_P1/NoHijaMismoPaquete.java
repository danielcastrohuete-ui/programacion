package edu.thepower.tema04POO2.modificadores_acceso_P1;

public class NoHijaMismoPaquete {
    public void validarVisibilidad() {
        Padre padre = new Padre();
        /*
        System.out.println("Atributo Público: " + atributoPublico);//No OK
        System.out.println("Atributo Protected: " + atributoProtected);//No OK
        System.out.println("Atributo Paquete: " + atributoPaquete);//No OK
        //System.out.println("Atributo Privado: " + atributoPrivado);//No OK
        System.out.println("Atributo Privado: " + getAtributoPrivado());//No OK
         */
        System.out.println("Atributo Público: " + padre.atributoPublico);//OK
        System.out.println("Atributo Protected: " + padre.atributoProtected);//OK
        System.out.println("Atributo Paquete: " + padre.atributoPaquete);//OK
        //System.out.println("Atributo Privado: " + padre.atributoPrivado);//No OK
        System.out.println("Atributo Privado: " + padre.getAtributoPrivado());//OK
    }
}
