package Intermedios;

import java.util.Scanner;

//Menu con while
public class Ejercicio23 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int opcion=0, num1, num2, suma, resta, mult;

        System.out.println("Ingrese el primero número");
        num1 = leer.nextInt();
        System.out.println("Ingrese el segundo número");
        num2 = leer.nextInt();

        while (opcion != 4){
            System.out.println("\nElija una opción:");
            System.out.println("\n----------MENU--------");
            System.out.println("1. Sumar \n2. Restar \n3. Multiplicar \n4. Salir");

            opcion = leer.nextInt();
            switch (opcion){
                case 1:
                    suma = num1 + num2;
                    System.out.println("La suma del primer número más el segundo: " + suma);
                    break;
                case 2:
                    resta = num1 - num2;
                    System.out.println("La resta del primer número más el segundo: " + resta);
                    break;
                case 3:
                    mult = num1 * num2;
                    System.out.println("La multiplicación de los dos números es: " + mult);
                    break;
                case 4:
                    System.out.println("Saliendo");
                    break;
                default:
                    System.out.println("Opción incorreta. Elija una opción del menú");
                    break;
            }
        }
    }
}
