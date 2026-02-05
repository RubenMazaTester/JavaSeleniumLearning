package OperacionesMatematicas;

public class EjerMatematico1 {
    static void main() {
        final var velocidadInicial = 15.24;
        final var aceleracion = 3.75;
        final var tiempo = 5;
        final var MRUV= velocidadInicial + (aceleracion*tiempo);
        System.out.printf("Para una velocidad inicial %.3f, una aceleración de %.3f y un tiempo %d se tiene una velocidad final de %.3f",velocidadInicial,aceleracion,tiempo,MRUV);
    }
}
