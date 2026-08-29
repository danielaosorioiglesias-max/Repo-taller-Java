package Basicos;

import java.text.DecimalFormat;
import java.util.Scanner;

//Promedio tres notas.
public class Ejercicio5 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        double nota1, nota2, nota3, prom;

        System.out.println("Ingrese la nota 1");
        nota1 = leer.nextDouble();
        System.out.println("Ingrese la nota 2");
        nota2 = leer.nextDouble();
        System.out.println("Ingrese la nota 3");
        nota3 = leer.nextDouble();
        prom = (nota1 + nota2 + nota3)/3.0;
        DecimalFormat df = new DecimalFormat("#.##");

        System.out.println("El promedio de las notas es: " + df.format(prom));
    }
}
