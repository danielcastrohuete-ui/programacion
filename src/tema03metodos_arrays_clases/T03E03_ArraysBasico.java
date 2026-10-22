package tema03metodos_arrays_clases;

public class T03E03_ArraysBasico {
    public static void main(String[] args) {
        //declaración de arrays
        int[] numeros = {10,20,30,40,50};

        //acceder a un elemento dentro del array
        System.out.println("El 5º elemento del array es: " + numeros[4]);

        //como sabemos la longitud del array
        System.out.println("El array contiene: " + numeros.length);

        //recorrer un array y mostrar su contenido
        for(int i = 0; i <  numeros.length; i++){
            System.out.println("El elemeto " + (i+1) + " es " + numeros[i]);
        }
    }
}
