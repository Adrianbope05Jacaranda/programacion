package boletin1;

import java.util.Scanner;

public class ejercicio14 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número (negativo para salir): ");
        int numero = Integer.valueOf(sc.nextLine());

        while (numero >= 0) {
            System.out.println("El cuadrado de " + numero + " es: " + (numero * numero));
            System.out.print("Introduce otro número (negativo para salir): ");
            numero = Integer.valueOf(sc.nextLine());
        }

        System.out.println("Programa finalizado.");
        sc.close();
    }
}