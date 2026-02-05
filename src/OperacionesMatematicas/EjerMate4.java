package OperacionesMatematicas;

public class EjerMate4 {
    static void main() {
        final var radio = 25;
        final var area = Math.PI*(Math.pow(radio,2));
        final var peri = 2 * Math.PI *radio;
        System.out.printf("Para un radio de %d se tiene un peri de %.3f y un area de %.3f", radio, peri, area);
    }
}
