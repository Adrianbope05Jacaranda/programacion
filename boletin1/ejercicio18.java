package boletin1;

import java.util.Scanner;

public class ejercicio18 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos términos de Fibonacci quieres mostrar?: ");
        int cantidadTerminos = Integer.valueOf(sc.nextLine());

        if (cantidadTerminos <= 0) {
            System.out.println("Introduce un número mayor que 0.");
        } else {
            long terminoAnterior = 0;
            long terminoActual = 1;

            System.out.print("Serie de Fibonacci: ");
            for (int posicion = 1; posicion <= cantidadTerminos; posicion++) {
                System.out.print(terminoAnterior);
                if (posicion < cantidadTerminos) {
                    System.out.print(", ");
                }
                long siguienteTermino = terminoAnterior + terminoActual;
                terminoAnterior = terminoActual;
                terminoActual = siguienteTermino;
            }
            System.out.println();
        }

        sc.close();
    }
}