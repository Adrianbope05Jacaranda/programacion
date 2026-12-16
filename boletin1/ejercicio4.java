package boletin1;

import java.util.Scanner;

public class ejercicio4 {

	public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
int num = 0;
int contador=0;
int suma=0;
int mayor =0;
do {
	System.out.println("Introduce un numero:");
	num = Integer.valueOf(sc.nextLine());
	if (num>0 & num<10000) {
		
		contador++;
		suma+=num;
		if (num>mayor) {
			mayor=num;
	}
	}
}while(num>0 & num<10000);
System.out.println("se han ingrasado "+contador+" numeros y el numero mas grande es "+mayor+" y el promedio es de "+ suma/contador);
	}
}
