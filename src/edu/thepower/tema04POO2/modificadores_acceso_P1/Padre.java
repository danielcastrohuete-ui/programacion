package edu.thepower.tema04POO2.modificadores_acceso_P1;

public class Padre {
    public String atributoPublico = "Atributo Público";
    protected String atributoProtected = "Atributo Protected";
    String atributoPaquete = "Atributo Paquete";
    private String atributoPrivado = "Atributo Privado";

    public String getAtributoPrivado(){
        return atributoPrivado;
    }
}
