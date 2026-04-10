package ejercicio9;

import java.security.PublicKey;
import java.util.Scanner;

public class ejercicio9 {

	static Scanner entrada = new Scanner (System.in);
	
	 static int puntajemax = 0;
	    static int puntaje1;
		static char opcion='n';
		
	public static void main (String[] args) {

		mostrarMejorPuntaje();
		
		do{
			mostrarMenu();
											
			switch ( opcion ) {
			
			case '1': 
				
				registrarPuntaje();
			
			   break;
				
			case '2': 	
				mostrarMejorPuntaje();
				 			
			    break;
			    
			case '3': 
				System.out.println("Saliendo");
				break;
				
			default:
				break;
			}
			
		} while (opcion != '3');
	
}

	private static void validarIngreso() {
	
		while ( puntaje1 < 0 || puntaje1 > 500 ) {
 
			
		  System.err.println("Puntaje incorrecto. Vuelve a ingresarlo.");
		  puntaje1 = entrada.nextInt();
			
		}
		
	}

	public static void mostrarMenu() {
		System.out.println("------MENU------");
		System.out.println("Seleccione una opcion: ");	
		System.out.println("1-Registrar puntaje.");	
		System.out.println("2-Mostrar mejor puntaje.");
		System.out.println("3-Salir.");
	
	opcion = entrada.next().toUpperCase().charAt(0);
	
}

	public static void registrarPuntaje() {

		System.out.println("Ingrese puntaje: ");
		puntaje1 = entrada.nextInt();
		validarIngreso();
		
		if (puntaje1 > puntajemax) {
		puntajemax = puntaje1;
	}

 }

	public static  void mostrarMejorPuntaje() {
		System.out.println( "El récord actual es: " + puntajemax + " puntos");
	
}

}
