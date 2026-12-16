package boletin1;

import java.util.Scanner;

public class ejercicio10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Salario base: ");
        double salarioBase = Double.parseDouble(sc.nextLine());
        System.out.print("Antigüedad (años): ");
        int antiguedad = Integer.parseInt(sc.nextLine());
        System.out.print("Horas extra: ");
        int horasExtra = Integer.parseInt(sc.nextLine());

        if (salarioBase < 900 || salarioBase > 5000) {
            System.out.println("Error: el salario base no es válido (debe estar entre 900 y 5000 €).");
        } else if (antiguedad < 0) {
            System.out.println("Error: la antigüedad no puede ser negativa.");
        } else if (horasExtra < 0) {
            System.out.println("Error: las horas extra no pueden ser negativas.");
        } else {
            double bonificacion = 0.0;
            if (antiguedad >= 5) {
                double porcentaje = Math.min(antiguedad * 0.02, 0.20);
                bonificacion = salarioBase * porcentaje;
            }
            double pagoHorasExtra = horasExtra * 15.0;
            double salarioFinal = salarioBase + bonificacion + pagoHorasExtra;
            System.out.println("Salario final: " + salarioFinal + " €");
        }

        sc.close();
    }
}