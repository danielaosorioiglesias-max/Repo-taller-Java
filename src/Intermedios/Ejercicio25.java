package Intermedios;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Ejercicio25 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int i, n;
        double nota, prom, acum=0;
        DecimalFormat df = new DecimalFormat("#.##");

        System.out.println("Ingrese el número de notas a registrar");
        n = leer.nextInt();
        for (i=1; i<=n; i++){
            System.out.println("Ingrese la nota");
            nota = leer.nextDouble();
            acum += nota;
        }
         prom = acum/n;
        System.out.println("El promedio de las notas ingresadas es = " + prom);
    }
}
