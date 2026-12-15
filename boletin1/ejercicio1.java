package boletin1;

import java.util.Scanner;

public class ejercicio1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
	/*ejercicio realizado con do while*/	
		
		int numero_1;

		do {

			System.out.println("Introduce un número: "); 

			numero_1 = Integer.valueOf(sc.nextLine()); 

		}while(numero_1 < 0); 

		

		int numero_2; 

		do {

			System.out.println("Introduce otro número:");

			numero_2 = Integer.valueOf(sc.nextLine());

		}while(numero_2 < 0);

		

		

		int mayor = numero_1;

		int menor = numero_2; 

		

		if (numero_1 < numero_2) {

			mayor = numero_2; 

			menor = numero_1;

		}

		

		/*echo con for*/
		/*for(int i=menor; i<=mayor; i++) {

			System.out.println(i);

		}*/

		
		int i=0;
		/*echo con while*/
		while (i<=mayor) {
			System.out.println(i);
			i++;
		}
	}



}
