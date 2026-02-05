package Prints;

public class EjerPrintf {
    static void main() {
        final var numeroDeGatos = 5;
        final var peso = 80.3;
        final var libroFavorito="Blood meridian";
        final var esBajo = false;
        final var inicial ='J';
        System.out.printf("Hola tengo %d gatos %n %f es mi peso %n Mi libro fav es %s y " +
                        "lo leo siempre %n Mi inicial es %c %n Soy bajo? %b",
                numeroDeGatos, peso, libroFavorito, inicial, esBajo);
    }
}
