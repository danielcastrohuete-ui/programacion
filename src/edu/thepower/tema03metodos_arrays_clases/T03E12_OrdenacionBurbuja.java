package edu.thepower.tema03metodos_arrays_clases;

public class T03E12_OrdenacionBurbuja {
    public static void main(String[] args) {
        int[] n ={1,2,4,3};
        int temp;
        boolean cambio = true;
        for(int i = 0; i < n.length - 1 && cambio; i++){
            cambio = false;
            for (int j = 0; j < n.length - 1 - i; j++){
                if (n[j] > n[j+1]){
                    temp = n[j];
                    n[j] = n[j+1];
                    n[j+1] = temp;
                    cambio = true;
                }
            }
        }
        for (int num: n){
            System.out.println(num + " ");
        }
    }

}