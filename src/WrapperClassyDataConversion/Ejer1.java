package WrapperClassyDataConversion;

import java.lang.reflect.Type;

public class Ejer1 {
    static void main() {
        final var precio1= "45.50";
        final var precio2= "32.20";
        final var precio3= "75.12";

        final var sumaParseada = calcularSuma(precio1,precio2,precio3);


        imprimirSuma(sumaParseada);
    }
    static double calcularSuma(String precio1, String precio2, String precio3){
        final var parseo1 = Double.parseDouble(precio1);
        final var parseo2 = Double.parseDouble(precio2);
        final var parseo3 = Double.parseDouble(precio3);

        return parseo1+parseo2+parseo3;
    }
    static void imprimirSuma(double calcularSuma){
        System.out.printf("El precio total es %.3f",calcularSuma);

    }
}
