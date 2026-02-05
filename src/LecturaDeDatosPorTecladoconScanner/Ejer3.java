package LecturaDeDatosPorTecladoconScanner;

import java.util.Scanner;

public class Ejer3 {
    static void main() {
        final var scanner = new Scanner(System.in);

        System.out.println("Di tu edad: ");
        final var edad = scanner.nextInt();

        System.out.println("Di tu estatura: ");
        final var estatura = scanner.nextDouble();

        System.out.println("Di tu nombre: ");
        final var nombre = scanner.next();

        scanner.close();

        imprimirResultado(edad,estatura, nombre);
    }
    static void imprimirResultado(int edad, double estatura, String nombre)
    {
        System.out.printf("Tu edad es %d y tu estatura es %.2f y tu nombre es %s",edad,estatura,nombre);
    }
}