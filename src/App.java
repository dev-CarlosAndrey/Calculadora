import java.util.Locale;

import Entities.Calculadora;

public class App {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Calculadora calc = new Calculadora(10);

        System.out.println("Área do círculo: " + calc.calculaArea());
        System.out.println("Perímetro do círculo: " + calc.calculaPerimetro());

        calc.setRaio(20);

        System.out.println("Área do círculo: " + calc.calculaArea());
        System.out.println("Perímetro do círculo: " + calc.calculaPerimetro());

        System.out.println(" -----------------> Retângulo <---------------------");

        Calculadora.calculaRetangulo(4.0, 3.0);
    }
}
