package boletin1;

import java.util.Scanner;

public class ejercicio19 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el valor del radio: ");
        double radio = Double.parseDouble(sc.nextLine());

        if (radio < 0) {
            System.out.println("El radio no puede ser negativo.");
        } else {
            System.out.println("\nElige la operación a realizar:");
            System.out.println("1. Calcular área del círculo");
            System.out.println("2. Calcular longitud del círculo");
            System.out.println("3. Calcular volumen de la esfera");
            System.out.print("Opción: ");
            int opcionElegida = Integer.valueOf(sc.nextLine());

            switch (opcionElegida) {
                case 1:
                    System.out.println("Área del círculo: " + (Math.PI * radio * radio));
                    break;
                case 2:
                    System.out.println("Longitud del círculo: " + (2 * Math.PI * radio));
                    break;
                case 3:
                    System.out.println("Volumen de la esfera: " + ((4.0 / 3.0) * Math.PI * Math.pow(radio, 3)));
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }

        sc.close();
    }
}