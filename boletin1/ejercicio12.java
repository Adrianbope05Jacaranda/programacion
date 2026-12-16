package boletin1;

import java.util.Scanner;

public class ejercicio12 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Primer número entero positivo: ");
        int primerNumero = Integer.valueOf(sc.nextLine());
        System.out.print("Segundo número entero positivo: ");
        int segundoNumero = Integer.valueOf(sc.nextLine());

        if (primerNumero <= 0 || segundoNumero <= 0) {
            System.out.println("Error: ambos números deben ser enteros positivos.");
        } else {
            int sumaDivisoresPrimero = 0;
            for (int divisor = 1; divisor <= primerNumero / 2; divisor++) {
                if (primerNumero % divisor == 0) {
                    sumaDivisoresPrimero += divisor;
                }
            }

            int sumaDivisoresSegundo = 0;
            for (int divisor = 1; divisor <= segundoNumero / 2; divisor++) {
                if (segundoNumero % divisor == 0) {
                    sumaDivisoresSegundo += divisor;
                }
            }

            boolean sonAmigos = (sumaDivisoresPrimero == segundoNumero && sumaDivisoresSegundo == primerNumero);
            if (sonAmigos) {
                System.out.println(primerNumero + " y " + segundoNumero + " son números amigos.");
            } else {
                System.out.println(primerNumero + " y " + segundoNumero + " NO son números amigos.");
            }
        }

        sc.close();
    }
}