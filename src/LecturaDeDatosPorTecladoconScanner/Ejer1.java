package LecturaDeDatosPorTecladoconScanner;

import java.util.Scanner;

public class Ejer1 {
    static void main() {
        final var scanner = new Scanner(System.in);
        //Aquí inicializamos el scaneo, ahora seguirá el print para indicar ingreso de texto
        System.out.println("Ingrese número: ");
        final var numero = scanner.nextInt();

        scanner.close();

        System.out.printf("El escaner leyó el número: %d",numero);
    }
}
