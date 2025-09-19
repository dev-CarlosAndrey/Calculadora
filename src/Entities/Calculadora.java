package Entities;

public class Calculadora {
    public static final double PI = 3.14159;
    private double raio;

    public Calculadora(double raio){
        this.raio = raio;
    }

    public double getRaio(){
        return raio;
    }

    public void setRaio(double raio){
        this.raio = raio;
    }

    public double calculaArea(){
        return PI * Math.pow(raio, 2);
    }

    public double calculaPerimetro(){
        return 2*PI*raio;
    }

    public static void calculaRetangulo(double largura, double altura){
        double area = largura *altura;
        double perimetro = 2*(largura + altura);
        double diagonal = Math.sqrt(Math.pow(largura, 2) + Math.pow(altura, 2));

        System.out.println("Área do retângulo: " + area);
        System.out.println("Perímetro do retângulo: " + perimetro);
        System.out.println("Diagonal do retângulo: " + diagonal);
    }
}
