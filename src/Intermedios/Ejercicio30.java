package Intermedios;

import java.text.DecimalFormat;
import java.util.Scanner;

//Ssitema de calificaciones.
public class Ejercicio30 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#.##");

        int n,i, aprobaron=0, reprobaron=0;
        double nota, sum_total=0, prom;

        System.out.println("Ingresa la cantidad de estudiantes del curso");
        n = leer.nextInt();

        for(i=0; i < n; i++){
            System.out.println("Ingrese la nota del estudiante " + (i+1));
            nota = leer.nextDouble();
            sum_total += nota;

            if(nota>=3.0){
                aprobaron+=1;
            }else {
                reprobaron+=1;
            }
        }
        prom = sum_total / n;
        System.out.println("El promedio del curso es " + df.format(prom));
        System.out.println("Aprobaron " + aprobaron + " estudiantes");
        System.out.println("Reprobaron " + reprobaron + " estudiantes");
    }
}
