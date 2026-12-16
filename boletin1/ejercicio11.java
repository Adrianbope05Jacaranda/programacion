package boletin1;

import java.util.Scanner;

public class ejercicio11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número entero positivo inicial: ");
        int inicio = Integer.valueOf(sc.nextLine());
        System.out.print("¿Cuántos números siguientes quieres sumar?: ");
        int num = Integer.valueOf(sc.nextLine());

        if (inicio <= 0 || num <= 0) {
            System.out.println("Error: ambos números deben ser enteros positivos.");
        } else {
            int suma = 0;
            for (int i = 1; i <= num; i++) {
                suma += (inicio + i);
            }
            System.out.println("La suma de los " + num + " números siguientes a " + inicio + " es: " + suma);
        }

        sc.close();
    }
}