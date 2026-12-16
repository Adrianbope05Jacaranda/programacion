package boletin1;

import java.util.Scanner;

public class ejercicio16 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalNumeros = 0;
        int sumaImpares = 0;
        int contadorImpares = 0;
        boolean hayPares = false;
        int mayorPar = Integer.MIN_VALUE;

        System.out.print("Introduce un número (negativo para terminar): ");
        int numeroIntroducido = Integer.valueOf(sc.nextLine());

        while (numeroIntroducido >= 0) {
            totalNumeros++;

            if (numeroIntroducido % 2 == 0) {
                if (!hayPares || numeroIntroducido > mayorPar) {
                    mayorPar = numeroIntroducido;
                    hayPares = true;
                }
            } else {
                sumaImpares += numeroIntroducido;
                contadorImpares++;
            }

            System.out.print("Introduce un número (negativo para terminar): ");
            numeroIntroducido = Integer.valueOf(sc.nextLine());
        }

        System.out.println("Total de números introducidos: " + totalNumeros);

        if (contadorImpares > 0) {
            System.out.println("Media entera de los impares: " + (sumaImpares / contadorImpares));
        } else {
            System.out.println("No se introdujeron números impares.");
        }

        if (hayPares) {
            System.out.println("Mayor de los números pares: " + mayorPar);
        } else {
            System.out.println("No se introdujeron números pares.");
        }

        sc.close();
    }
}