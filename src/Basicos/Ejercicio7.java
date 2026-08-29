package Basicos;

import java.util.Scanner;

//Par o impar
public class Ejercicio7 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int num;
        System.out.println("Ingrese el número para conocer si es par o impar");
        num = leer.nextInt();

        if (num % 2 == 0){
            System.out.println("El número es par");
        }else {
            System.out.println("El número es impar");
        }
    }
}
