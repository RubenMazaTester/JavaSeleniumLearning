package LecturaDeDatosPorTecladoconScanner;

import java.util.Scanner;

public class Ejer2 {
    static void main() {
        final var scanner = new Scanner(System.in);
        System.out.println("Di tu edad: ");
        System.out.println("Di tu estatura: ");

        final var edad = scanner.nextInt();
        final var estatura = scanner.nextDouble();

        scanner.close();

        imprimirResultado(edad,estatura);
    }
    static void imprimirResultado(int edad, double estatura){
        System.out.printf("Tu edad es %d y tu estatura es %.2f",edad,estatura);
    }
}
