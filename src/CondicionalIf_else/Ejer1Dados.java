package CondicionalIf_else;

import DeclaraciónDeMétodos.RandomUtilities;

import java.util.Scanner;

public class Ejer1Dados {
    static void main() {
        final var scanner = new Scanner(System.in);

        System.out.println("Di un número del 1 al 6");
        final var numIngresado = scanner.nextInt();

        scanner.close();

        if (validarNumero(numIngresado)){
            final var numeroAleatorio = RandomUtilities.
        } else {
            System.out.println("Numero no válido");
        }
    }
    static boolean validarNumero (int num){
        return (num>=1) && (num<=6);
    }
    static void mostrarMensajeGanador(int numjugador, int numrandom){
        if (numjugador==numrandom){
            System.out.println("Ganaste");
        } else{
            System.out.println("Perdiste");
        }

    }
}
