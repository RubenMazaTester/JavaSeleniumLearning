package OperacionesMatematicas;

public class EjerMatematico2 {
    static void main() {
        final var aceleracion = 100.5032;
        final var masa = 76.1265;
        final var fuerza =aceleracion*masa;
        System.out.printf("Para una masa de %.4f y aceleracion de %.4f" +
                "tenemos una fuerza de %.4f",masa,aceleracion,fuerza);

    }
}
