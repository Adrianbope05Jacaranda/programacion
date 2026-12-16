package boletin1;

import java.util.Scanner;

public class ejercicio15 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Número 1: ");
        double numeroActual = Double.parseDouble(sc.nextLine());
        double valorMaximo = numeroActual;
        double valorMinimo = numeroActual;

        for (int indice = 2; indice <= 10; indice++) {
            System.out.print("Número " + indice + ": ");
            numeroActual = Double.parseDouble(sc.nextLine());
            if (numeroActual > valorMaximo) {
                valorMaximo = numeroActual;
            }
            if (numeroActual < valorMinimo) {
                valorMinimo = numeroActual;
            }
        }

        System.out.println("Máximo: " + valorMaximo);
        System.out.println("Mínimo: " + valorMinimo);

        sc.close();
    }
}