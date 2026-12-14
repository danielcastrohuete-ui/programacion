package edu.thepower.tema04POO2.T04E02;

abstract class Forma{
    public abstract double calcularArea();
    public abstract double calcularPerimetro();
}

class Circulo extends Forma{
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
}


class Cuadrado extends Forma{
    private double lado;

    public Cuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return lado * 4;
    }
}


class Rectangulo extends Forma{
    private double base;
    private double altura;


    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }
}


class Rombo extends Forma{
    private double diagonalMenor;
    private double diagonalMayor;

    public Rombo(double diagonalMenor, double diagonalMayor) {
        this.diagonalMenor = diagonalMenor;
        this.diagonalMayor = diagonalMayor;
    }

    @Override
    public double calcularArea() {
        return (diagonalMayor * diagonalMenor) / 2;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * Math.sqrt(Math.pow(diagonalMenor / 2, 2) + Math.pow(diagonalMayor / 2, 2));
    }
}


class CalculadoraTotales {
/*
    public static double calcularTotalAreas(Object[] formas) {
        double totalAreas = 0;

        for (Object forma : formas) {
            /*
            if (forma instanceof Circulo circulo) {
                totalAreas += circulo.calcularArea();
            } else if (forma instanceof Cuadrado cuadrado) {
                totalAreas += cuadrado.calcularArea();
            } else if (forma instanceof Rectangulo rectangulo) {
                totalAreas += rectangulo.calcularArea();
            }
            */

            /*
            totalAreas += switch (forma){
                case Circulo cir -> cir.calcularArea();
                case Cuadrado  cua -> cua.calcularArea();
                case Rectangulo rec -> rec.calcularArea();
                default -> 0;
            };
            */
     public static double calcularTotalAreas (Forma[]formas){
         double totalAreas = 0;
         for(Forma forma : formas){
             totalAreas += forma.calcularArea();
         }

         return totalAreas;
     }

     public static double calcularTotalPerimetro(Forma[] formas){
         double totalPerimetros = 0;
         for (Forma forma : formas){
             totalPerimetros += forma.calcularPerimetro();
         }

         return totalPerimetros;
     }
}

public class Formas {


    public static void main(String[] args) {
        Forma[] formas = new Forma[4];
        formas[0] = new Circulo(10);
        formas[1] = new Cuadrado(10);
        formas[2] = new Rectangulo(10, 20);
        formas[3] = new Rombo(5, 8);

        System.out.printf("Área total: %,.2f cm2", CalculadoraTotales.calcularTotalAreas(formas));
        System.out.printf("\nPerímetro total: %,.2f cm2", CalculadoraTotales.calcularTotalPerimetro(formas));
    }


}