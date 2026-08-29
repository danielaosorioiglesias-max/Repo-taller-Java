package Basicos;

import java.util.Scanner;

//Area y perimetro de un rectángulo.
public class Ejercicio2 {
    static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);

        double base, altura, area, perimetro;

        System.out.println("Ingrese la base del rectángulo");
        base = Leer.nextDouble();
        System.out.println("Ingrese la altura del rectángulo");
        altura = Leer.nextDouble();
        area = base*altura;
        perimetro = 2*(base+altura);
        System.out.println("El área del rectángulo es: " + area);
        System.out.println("El perímetro del rectángulo es: " + perimetro);
    }
}
