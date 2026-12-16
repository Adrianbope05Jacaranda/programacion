package boletin1;

import java.util.Scanner;

public class ejercicio2 {

	public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
int inicio=0;
int multiplo=0;
int contador =1;
String resultado ="";
do{
	System.out.println("introduce el numero que quieres que empieze: ");
inicio=Integer.valueOf(sc.nextLine());
}while (inicio<0);

do {
	System.out.println("Introduce el numero que quieras saber los multiplos: ");
	multiplo =Integer.valueOf(sc.nextLine());
	
}while (multiplo<0);


	
do {
	inicio++;
	if(inicio % multiplo ==0) {
		contador++;
		resultado+=inicio+" ";
	}
}while (contador<=10);
System.out.println(resultado);
}
}
