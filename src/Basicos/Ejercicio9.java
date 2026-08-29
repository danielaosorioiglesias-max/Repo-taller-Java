package Basicos;

import java.util.Scanner;

//Mayoría de edad
public class Ejercicio9 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int edad;

        System.out.println("Ingrese la edad para saber si es menor o mayor de edad");
        edad = leer.nextInt();
        if (edad >= 18){
            System.out.println("Es mayor de edad");
        }else {
            System.out.println("Es menor de edad");
        }
    }
}
