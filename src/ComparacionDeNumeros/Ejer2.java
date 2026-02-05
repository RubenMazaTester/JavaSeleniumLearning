package ComparacionDeNumeros;

import java.util.Scanner;

public class Ejer2 {
    static void main() {
        final var scanner = new Scanner(System.in);

        System.out.println("Di el primer numero:");
        final var a = scanner.nextInt();

        System.out.println("Di el 2do numero");
        final var b = scanner.nextInt();

        scanner.close();

        final var resultado = sonIguales(a,b);

        imprimirResultado(a,b,resultado);
    }
    static boolean sonIguales(int a, int b){
        return a==b;

    }
    static void imprimirResultado(int a, int b, boolean igual){
        System.out.printf("El número %d es igual al número %d?%n%b",a,b,igual);
    }
}
