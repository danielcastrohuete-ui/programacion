package edu.thepower.tema02condicionesybucles;

public class T02E08_Pares1a50 {
    public static void main() {
        for (int i = 1; i <= 50; i++){
            if (i % 2 == 0 ){
                System.out.print(i + " ");
            }
        }
        int i = 1;
        while (i <= 50){
            if (i % 2 == 0){
                System.out.print(i + " ");
            }
            i++;
        }
    }
}
