package OperacionesMatematicas;

public class EjerMate3 {
    static void main() {
        final var cateto1 =55.12;
        final var cateto2 =23.12;
        final var hipotenusa = Math.sqrt((Math.pow(cateto1,2))+ (Math.pow(cateto2,2)) );
        System.out.printf("Para los catetos %.2f y %.2f tenemos una hipotenusa de %.3f", cateto1, cateto2, hipotenusa);
    }
}
