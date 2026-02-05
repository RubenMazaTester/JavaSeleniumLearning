package ComparacionDeNumeros;

import java.util.Random;
import java.util.Scanner;

public class Ejer3 {
    static void main() {
        final var scanner = new Scanner(System.in);

        System.out.println("Di un numero: ");
        final var a=scanner.nextInt();

        scanner.close();

        final var resultadopar = esPar(a);
        final var resultado5 = esMultiplo5(a);

        imprimirResultado(a,resultadopar,resultado5);

    }
    static boolean esPar(int num){
        return num%2==0;
    }
    static boolean esMultiplo5(int num) {
        return num % 5 == 0;
    }

    static void imprimirResultado(int num, boolean par, boolean cinco){
        System.out.printf("El número %d es par? %b%nEl número es múltiplo de 5? %b",num,par,cinco);
    }
}
