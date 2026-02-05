package DeclaraciónDeMétodos;

import java.util.Random;

public class EjerRandom {
    static void main() {
        final var random = new Random();

        final var randomInt=RandomUtilities.generarRandomint(20,100,random);

        final var randomDouble=RandomUtilities.generarRandomDouble(100,200,random);

        System.out.printf("El entero es %d y el float es %.3f",randomInt, randomDouble);


    }

    }


