package ComparacionDeNumeros;

import java.util.Random;

public class Ejer1 {
    static void main() {
        final var random = new Random();

        final var a = 20;
        final var b = 100;

        final var numRandom = random.nextInt(b-a+1)+a;

        final var resultado = esNegativo(numRandom);

        imprimirResultado(numRandom, resultado);


    }
    static boolean esNegativo (int num){
        return  num <=0;

    }

    static void imprimirResultado(int num, boolean esneg){
        System.out.printf("El número %d es negativo?%n%b",num, esneg);
    }
}
