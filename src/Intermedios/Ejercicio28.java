package Intermedios;

import java.util.Scanner;

//Invertir los digitos de un numero.
public class Ejercicio28 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int numero, digito, invertido=0;

        System.out.println("Ingresa un número entero positivo");
        numero = leer.nextInt();

        while(numero > 0){
            digito = numero % 10;
            invertido = invertido *10 + digito;
            numero = numero / 10;
        }
        System.out.println("El número invertido es " + invertido);
    }
}
