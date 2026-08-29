package Intermedios;

import java.util.Scanner;

//Tabla de multiplicar completa. Ciclos anidados
public class Ejercicio21 {
    static void main(String[] args) {

        int i, j;
        System.out.println("Estas son las tablas de multiplicar de 1 a 10");

        for(i=0; i<=10; i++){
            System.out.println("\nTabla  del " + i );
            System.out.println("-------------------");
            for (j=0; j<=10; j++){
                System.out.println(i + " X " + j + " = " + (i*j));
            }
        }
    }
}
