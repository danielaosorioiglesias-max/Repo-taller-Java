package Basicos;
import java.util.Scanner;

public class Ejercicio1 {

    /// Mi primera variable.
    static void main(String[] args) {
        Scanner Imprimir = new Scanner(System.in);

        int age = 33;
        String name = "Daniela Osorio";
        boolean status = true;
        double height = 1.55;
        String stratustext = "";

        if (status == true) {
            stratustext = "estoy matriculado";
        }
        else{
            stratustext = "no estoy matriculada";
        }
        System.out.println("Hola, soy " + name + " . Mi edad es " + age + " años y mi estatura es " + height + "m. El estado de mi matricula es " + status );
    }
}
