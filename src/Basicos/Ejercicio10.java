package Basicos;

import java.util.Scanner;

//Aprobado o reprobado.
public class Ejercicio10 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        double nota;
        System.out.println("Ingrese la nota final del estudiante");
        nota = leer.nextDouble();

        if(nota >=3.0){
            System.out.println("El estudiante aprobó");
        }else {
            System.out.println("El estudiante reprobó");
        }
    }
}
