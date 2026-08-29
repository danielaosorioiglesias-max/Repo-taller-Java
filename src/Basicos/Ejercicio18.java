package Basicos;

import java.util.Scanner;

//Conteo regresivo con while.
public class Ejercicio18 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int n;
        System.out.println("Ingrese un número entero positivo desde el cual desea hacer la cuenta regresiva:");
        n = leer.nextInt();


       if (n > 0){
            while (n >= 1){
                System.out.println(n);
                n--;
            }
       }else{
            System.out.println("El número debe ser positivo");
       }
    }
}
