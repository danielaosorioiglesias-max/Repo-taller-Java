package Basicos;

import java.text.DecimalFormat;
import java.util.Scanner;

//Conversor de moneda.
public class Ejercicio6 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        double cop, usd;
        final double tasa = 3074;
        DecimalFormat df = new DecimalFormat("#.##");
        System.out.println("Ingrese la cantidad en pesos que desea convertir");
        cop = leer.nextDouble();
        usd = cop/tasa;

        System.out.println("La cantidad en dolares es: " + df.format(usd));




    }
}
