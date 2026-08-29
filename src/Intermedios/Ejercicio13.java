package Intermedios;

import java.util.Scanner;

//Año Bisiesto.
public class Ejercicio13 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int year;
        System.out.println("Ingrese un año");
        year = leer.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0){
            System.out.println("El año es bisiesto");
        }else {
            System.out.println("El año no es bisiesto");
        }
    }
}
