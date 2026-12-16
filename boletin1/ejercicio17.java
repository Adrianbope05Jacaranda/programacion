package boletin1;

import java.util.Scanner;

public class ejercicio17 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cantidadNumeros;
        do {
            System.out.print("¿Cuántos números positivos quieres introducir?: ");
            cantidadNumeros = Integer.valueOf(sc.nextLine());
            if (cantidadNumeros <= 0) {
                System.out.println("Debes introducir una cantidad positiva.");
            }
        } while (cantidadNumeros <= 0);

        double sumaTotal = 0;
        double productoTotal = 1;

        for (int indice = 1; indice <= cantidadNumeros; indice++) {
            double valorPositivo;
            do {
                System.out.print("Introduce el número positivo " + indice + ": ");
                valorPositivo = Double.parseDouble(sc.nextLine());
                if (valorPositivo <= 0) {
                    System.out.println("El número debe ser positivo. Inténtalo de nuevo.");
                }
            } while (valorPositivo <= 0);

            sumaTotal += valorPositivo;
            productoTotal *= valorPositivo;
        }

        double mediaAritmetica = sumaTotal / cantidadNumeros;

        System.out.println("Suma: " + sumaTotal);
        System.out.println("Media: " + mediaAritmetica);
        System.out.println("Producto: " + productoTotal);

        sc.close();
    }
}