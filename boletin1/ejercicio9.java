package boletin1;

import java.util.Scanner;

public class ejercicio9 {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Dime un caracter: ");
char caracter =sc.nextLine().charAt(0);
if (Character.isUpperCase(caracter)) {
	System.out.println("Letra mayuscula");
}else if (Character.isLowerCase(caracter)) {
	System.out.println("Letra minuscula");
}else if(Character.isDigit(caracter)) {
	System.out.println("Es un digito");
}else if(caracter==',' || caracter=='.' || caracter==':'|| caracter==';'){
	System.out.println("Signo de puntuacion");
}else if(caracter==' ') {
	System.out.println("Espacio en blanco");
}else if(caracter== '(' || caracter==')' || caracter=='{' || caracter=='}' )
{
	System.out.println("Parentesis o llaves");
}else {
	System.out.println("otro caracter");
}

	}

}
