package edu.thepower.tema04POO2.modificadores_acceso_Test;

import edu.thepower.tema04POO2.modificadores_acceso_P1.HijaMismoPaquete;
import edu.thepower.tema04POO2.modificadores_acceso_P1.NoHijaMismoPaquete;
import edu.thepower.tema04POO2.modificadores_acceso_P2.HijaDistintoPaquete;
import edu.thepower.tema04POO2.modificadores_acceso_P2.NoHijaDistintoPaquete;

public class TestModificadoresAcceso {
    static void main(String[] args) {
        HijaMismoPaquete hijaMismoPaquete = new HijaMismoPaquete();
        NoHijaMismoPaquete noHijaMismoPaquete = new NoHijaMismoPaquete();
        HijaDistintoPaquete hijaDistintoPaquete = new HijaDistintoPaquete();
        NoHijaDistintoPaquete noHijaDistintoPaquete = new NoHijaDistintoPaquete();

        System.out.println("***Hija mismo paquete***");
        hijaMismoPaquete.validarVisibilidad();

        System.out.println("***No Hija mismo paquete***");
        noHijaMismoPaquete.validarVisibilidad();

        System.out.println("***Hija distinto paquete***");
        hijaDistintoPaquete.validarVisibilidad();

        System.out.println("***No Hija distinto paquete***");
        noHijaDistintoPaquete.validarVisibilidad();

        System.out.println(hijaMismoPaquete);
    }
}
