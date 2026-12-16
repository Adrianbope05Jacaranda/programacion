package boletin1;

import java.util.Scanner;

public class ejercicio7 {

	public static void main(String[] args) {
Scanner sc=new Scanner (System.in);
System.out.println("introduce un numero");
int num1=Integer.valueOf(sc.nextLine());
System.out.println("Introcuce otro numero");
int num2=Integer.valueOf(sc.nextLine());
sc.close();
System.out.println(num1%num2==0 || num2%num1==0);
	}

}
