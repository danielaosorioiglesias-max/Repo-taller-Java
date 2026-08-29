package Intermedios;

import java.util.Scanner;

//Cajero con intentos limitados.
public class Ejercicio26 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        final String clave = "12345";
        int intento  =1;
        String ingreso = "";

       do{
           System.out.println("Ingresa tu contraseña");
           ingreso = leer.next();
           intento ++;
           if (!ingreso.equals(clave) && intento<=3){
               System.out.println("Clave incorrecta. Intentelo nuevamente - Tienes " + (4-intento) + " intentos");
           }
       }while (!ingreso.equals(clave) && intento<=3);

        if (ingreso.equals(clave)){
            System.out.println("Acceso concedido");
        }else {
            System.out.println("Acceso Bloqueado");
        }
    }
}
