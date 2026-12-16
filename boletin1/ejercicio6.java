package boletin1;

import java.util.Scanner;

public class ejercicio6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el dividendo:");
        int dividendo = Integer.parseInt(sc.nextLine());

        System.out.println("Introduce el divisor:");
        int divisor = Integer.parseInt(sc.nextLine());

        int cociente = 0;
        int resto = dividendo;

        while (resto >= divisor) {
            resto -= divisor;
            cociente++;
        }

        System.out.println("Cociente: " + cociente);
        System.out.println("Resto: " + resto);
        sc.close();
    }
}