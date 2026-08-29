package Intermedios;

import java.text.DecimalFormat;
import java.util.Scanner;

//Calculadora IMC
public class Ejercicio12 {
    static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);
        double peso, estatura, imc;
        DecimalFormat df = new DecimalFormat("#0.00");

        System.out.println("Ingrese su peso");
        peso = Leer.nextDouble();
        System.out.println("Ingrese su estatura");
        estatura = Leer.nextDouble();

        imc= peso/(Math.pow(estatura,2));

        if (imc < 18.5){
            System.out.println("Su IMC es: " + df.format(imc) + " en el rango de bajo peso");
        } else if (imc < 24.9 && imc >=18.5) {
            System.out.println("Su IMC es: " + df.format(imc) + " en el rango de peso normal");
        } else if (imc < 29.9 && imc >=25){
            System.out.println("Su IMC es: " + df.format(imc) + " en el rango de sobre peso");
        } else {
            System.out.println("Su IMC es: " + df.format(imc) + " en el rango de Obesidad");
        }
    }
}
