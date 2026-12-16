package boletin1;

import java.util.Scanner;

public class ejercicio13 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número entero positivo: ");
        int numero = Integer.valueOf(sc.nextLine());

        if (numero <= 0) {
            System.out.println("Error: el número debe ser entero positivo.");
        } else {
            int sumaDivisores = 0;
            for (int divisor = 1; divisor <= numero / 2; divisor++) {
                if (numero % divisor == 0) {
                    sumaDivisores += divisor;
                }
            }

            boolean esPerfecto = (sumaDivisores == numero);
            if (esPerfecto) {
                System.out.println(numero + " es un número perfecto.");
            } else {
                System.out.println(numero + " NO es un número perfecto.");
            }
        }

        sc.close();
    }
}