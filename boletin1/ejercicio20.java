package boletin1;

import java.util.Scanner;

public class ejercicio20 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] buzon = new String[3];
        int opcionPrincipal;

        do {
            System.out.println("\n--- CONTESTADOR GIMNASIO JACAFIT ---");
            System.out.println("1. Consultar número de mensajes");
            System.out.println("2. Consultar mensaje");
            System.out.println("3. Añadir mensaje");
            System.out.println("4. Borrar todos los mensajes");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcionPrincipal = Integer.valueOf(sc.nextLine());

            if (opcionPrincipal == 1) {
                int totalMensajes = 0;
                for (String mensajeGuardado : buzon) {
                    if (mensajeGuardado != null) {
                        totalMensajes++;
                    }
                }
                System.out.println("Número de mensajes: " + totalMensajes);
            } else if (opcionPrincipal == 2) {
                System.out.println("\nConsultar mensaje:");
                System.out.println("1. Mensaje número 1");
                System.out.println("2. Mensaje número 2");
                System.out.println("3. Mensaje número 3");
                System.out.print("Elige mensaje: ");
                int numeroMensaje = Integer.valueOf(sc.nextLine());

                if (numeroMensaje >= 1 && numeroMensaje <= 3) {
                    System.out.println("1. Oír");
                    System.out.println("2. Borrar");
                    System.out.print("Elige acción: ");
                    int accionElegida = Integer.valueOf(sc.nextLine());
                    int indiceBuzon = numeroMensaje - 1;

                    if (accionElegida == 1) {
                        if (buzon[indiceBuzon] == null) {
                            System.out.println("Error: el mensaje número " + numeroMensaje + " no existe.");
                        } else {
                            System.out.println("Mensaje " + numeroMensaje + ": " + buzon[indiceBuzon]);
                        }
                    } else if (accionElegida == 2) {
                        if (buzon[indiceBuzon] == null) {
                            System.out.println("El mensaje número " + numeroMensaje + " ya está vacío o no existe.");
                        } else {
                            buzon[indiceBuzon] = null;
                            System.out.println("Mensaje número " + numeroMensaje + " borrado.");
                        }
                    } else {
                        System.out.println("Acción no válida.");
                    }
                } else {
                    System.out.println("Número de mensaje no válido.");
                }
            } else if (opcionPrincipal == 3) {
                int posicionLibre = -1;
                boolean huecosBuscados = false;
                for (int indice = 0; indice < buzon.length; indice++) {
                    if (!huecosBuscados && buzon[indice] == null) {
                        posicionLibre = indice;
                        huecosBuscados = true;
                    }
                }

                if (posicionLibre == -1) {
                    System.out.println("Buzón completo");
                } else {
                    System.out.print("Escribe el nuevo mensaje: ");
                    buzon[posicionLibre] = sc.nextLine();
                    System.out.println("Mensaje guardado en la posición " + (posicionLibre + 1) + ".");
                }
            } else if (opcionPrincipal == 4) {
                for (int indice = 0; indice < buzon.length; indice++) {
                    buzon[indice] = null;
                }
                System.out.println("Todos los mensajes han sido borrados.");
            } else if (opcionPrincipal == 5) {
                System.out.println("Saliendo del contestador...");
            } else {
                System.out.println("Opción no válida.");
            }
        } while (opcionPrincipal != 5);

        sc.close();
    }
}