package AumentoYDecremento;

import LecturaDeDatosPorTecladoconScanner.ScannerManager;

import java.util.Random;
import java.util.Scanner;

public class Ejer1 {
    static void main() {
        final var scanner = new Scanner(System.in);
        final var random = new Random();

        var numero = ScannerManager.leerInt(scanner, "di un numero");

        numero++;

        System.out.printf("el numero ahora es %d %n", numero);

        final var min = 20;
        final var max = 100;

        var n  = random.nextInt(min, max+ 1) + min;

        numero+=n;

        System.out.printf("el numero ahora es %d", numero);
//el decremento es exactamenta igual solo cambias + por el -
    }
}
