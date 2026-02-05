package NumerosRandom;

import java.util.Random;

public class Ejer1 {
        static void main() {
            final var min =20;
            final var max =100;

            final var random =new Random();
            final var numRandom = random.nextInt(max-min+1)+min;
            final var area = Math.PI*(Math.pow(numRandom,2));
            final var peri = 2 * Math.PI *numRandom;
            System.out.printf("Para un radio de %d se tiene un peri de %.3f y un area de %.3f", numRandom, peri, area);
        }
    }
