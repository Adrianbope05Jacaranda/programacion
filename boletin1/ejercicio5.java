package boletin1;

import java.util.Scanner;

public class ejercicio5 {

	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("Digame un numero: ");
	int num1=Integer.valueOf(sc.nextLine());
	int resultado=0;
	System.out.println("Digame otro numero; ");
	int num2=Integer.valueOf(sc.nextLine());
	int contador=0;
	int num2_negativo=num2;
	if (num2<0) {
		num2=-num2;
	}
	do {
		resultado+=num1;
		contador++;
	}while (contador<num2);
	
	if (num1==0 || num2==0) {resultado=0;};
	
	if (num1 > 0 & num2_negativo < 0) {resultado = -resultado;}
	
	if(num1<0 & num2_negativo<0) {resultado= -resultado;}
	System.out.println("el resultado de la multiplicacion es "+resultado);
	}

}
