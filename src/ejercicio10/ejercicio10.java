package ejercicio10;

import java.util.Scanner;

import jdk.internal.misc.FileSystemOption;

public class ejercicio10 {

	static Scanner entrada = new Scanner (System.in);

	static String nombre;
	static double precio;
	
	public static void main(String[] args) {
		
		pedirDatos();
		imprimirEtiqueta(nombre, precio);
		validarPrecio();
		validarNombre();
	}
		
	private static void validarNombre() {
		
		while (nombre.isBlank()) {
			System.err.println("Nombre no valido. Vuelve a ingresarlo.");
			nombre = entrada.nextLine();
			
		}
		
	}

	private static void validarPrecio() {
		
		while ( precio < 0 ) {


			
		  System.err.println("Precio incorrecto. Vuelve a ingresarlo.");
		  precio = entrada.nextInt();
			
		}
		
	}
	private static void imprimirEtiqueta(String nombre, double precio) {
		System.out.println("PRODUCTO: " + nombre );
		System.out.println("PRECIO: $" + precio );
		
	}

	private static void pedirDatos() {
		
		System.out.println("Nombre del producto: ");
		nombre = entrada.nextLine();
		
		validarNombre();
		
		System.out.println("Precio del producto: ");
		precio = entrada.nextDouble();
		
		validarPrecio();
		
		
		
	}
	
}
