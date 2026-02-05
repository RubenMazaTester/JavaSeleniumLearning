package LecturaDeDatosPorTecladoconScanner;

import java.util.Scanner;

public class Ejer4ConScanMagnaer {
    static void main() {
        final var scanner = new Scanner(System.in);

        final var edad = ScannerManager.leerInt(scanner, "di tu edad");

        final var estatura = ScannerManager.leerDouble(scanner,"di tu estatura");

        final var nombre = ScannerManager.leerString(scanner,"di tu name");

        scanner.close();

        imprimirResultado(edad,estatura,nombre);


    }
    static void imprimirResultado(int edad, double estatura, String nombre)
    {
        System.out.printf("Tu edad es %d y tu estatura es %.2f y tu nombre es %s",edad,estatura,nombre);
    }
}
