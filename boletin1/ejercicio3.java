package boletin1;

import java.util.Scanner;

public class ejercicio3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		int mayor=0;
		int numero=0;
		do {
		System.out.println("introduzca un numero");
		numero=Integer.valueOf(sc.nextLine());
		if (numero>mayor){
			mayor=numero;
		}
		}while (numero>100);
System.out.println("el numero mas grande es: "+mayor);
	}

}
