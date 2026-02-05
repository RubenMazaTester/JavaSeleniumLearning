package MostrarDatosEnConsola;

public class Ejer1 {
    static void main() {
        final var nombre = "Jorge";
        final var apellido = "Garcia";
        final var edad = 52;
        final var peso = 81.3;
        final var esTitulado = false;
        final var aula = 'B';
        System.out.printf("Mi nombre es %s y mi apellido es %s %nTengo %d edad y  peso %.2fkg%nSoy titulado? %b. aun estudio en el aula %c" ,
                nombre, apellido,edad, peso,esTitulado,aula );
    }
}
