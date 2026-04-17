package ejecicio12;

import java.util.Scanner;

public class ejercicio12 {

	static Scanner entrada = new Scanner (System.in);
	
	public static void main(String[] args) {
		float decimal;
		
		System.out.println("Ingrese un numero: ");
		decimal =entrada.nextFloat();
		
        float numFinal = calculo(decimal);
        System.out.println("La parte decimal del numero es: " + numFinal);
	}

	private static float calculo(float decimal) {
	 int entero = (int) decimal;
		float resultado = decimal - entero;
	 
	 return resultado;
	}



		
	
     
	
}
