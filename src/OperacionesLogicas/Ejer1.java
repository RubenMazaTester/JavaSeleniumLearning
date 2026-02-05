package OperacionesLogicas;

import java.util.Random;

public class Ejer1 {
    static void main() {
        final var random = new Random();

        final var min = 20;
        final var max = 100;

        final var numRandom = random.nextInt(max-min+1)+min;

        final var cond1= calcularCondiciones1(numRandom);
        final var cond2= calcularCondiciones2(numRandom);

        System.out.printf("El número %d es par y mayor que 50?%n%b%n",numRandom,cond1);
        System.out.printf("El número %d es multiplo de 3 o es menor igual que 35?%n%b",numRandom,cond2);
    }
    static boolean calcularCondiciones1(int num){
        return (num%2==0) && (num>50);
    }
    static boolean calcularCondiciones2(int num){

        return (num%3==0) || (num<=35);
    }
}
