package ejercicio13;

import java.util.Scanner;

public class ejercicio13 {
	
	static Scanner entrada = new Scanner (System.in);

	public static void main(String[] args) {
		
		System.out.println("Ingrese una frase");
		String frase = entrada.nextLine().toLowerCase();
		
	
		int vocalesFinal = contarVocales(frase);
		System.out.println("La cantidad de vocales es: " + vocalesFinal);
		
	}
		private static int contarVocales(String frase) {
			int cantidadCaracteres = frase.length() ;
			int sumaVocales = 0;
			
			for (int i = 0; i < cantidadCaracteres ; i++) {
				 
				if ( frase.charAt( i ) == 'a' || 
						frase.charAt( i ) == 'e' ||
						frase.charAt( i ) == 'i'||
						frase.charAt( i ) == 'o' ||
						frase.charAt( i ) == 'u') {
					sumaVocales++;
				}
				
			}
			
			return sumaVocales;
		
	}
		
		
		
	}




