package boletin1;

import java.util.Scanner;

public class ejercicio8 {

	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("Introduzca un numero: ");
int numero1=Integer.valueOf(sc.nextLine());
System.out.println("Introduzca otro numero:");
int numero2=Integer.valueOf(sc.nextLine());
int mayor=numero1;
String resultado= "True";
if (numero2>mayor) {mayor=numero2;};
for (int i=1;i<=mayor;i++) {
	if(i%numero1==0 & i%numero2==0) {
		resultado="False";
	}
}
System.out.println(resultado);
	}

}
