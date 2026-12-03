package edu.thepower.tema04POO2.T04E00herencia_y_constructores;

public class Test {
    static void main(String[] args) {
        System.out.println("***Instanciación de la clase Padre***");
        Padre padre = new Padre("Mensaje clase Padre modificado");

        System.out.println("***Instanciación de la clase Hija***");
        Hija hija = new Hija();

        System.out.println("***Mostrar atributos clase Padre***");
        System.out.println(padre.mensajePadre);

        System.out.println("***Mostrar atributos clase Hija***");
        System.out.println(hija.mensajeHija);
        System.out.println(padre.mensajePadre);
    }
}
