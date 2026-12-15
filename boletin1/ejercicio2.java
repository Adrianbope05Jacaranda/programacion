package boletin1;

import java.util.Scanner;

public class ejercicio2 {

	public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
int inicio=0;
int multiplo=0;
int contador =0;
String resultado ="";
do{
	System.out.println("introduce el numero que quieres que empieze: ");
inicio=Integer.valueOf(sc.nextLine());
}while (inicio<0);

do {
	System.out.println("Introduce el numero que quieras saber los multiplos: ");
	multiplo =Integer.valueOf(sc.nextLine());
	
}while (multiplo<0);


System.out.println(resultado);
	}

}
