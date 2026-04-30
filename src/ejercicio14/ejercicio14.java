package ejercicio14;

import java.util.Scanner;

public class ejercicio14 {

	static Scanner entrada = new Scanner (System.in);

	public static void main(String[] args) {
		double supera = 15000;
		double monto2 = ingresarMonto();
		
		if ( monto2 > supera ) {
			 descuento(monto2);
		}
		else {
			System.out.println("El precio total: " + monto2 );

		}

	}
		
		
		 
		 
	

	private static double ingresarMonto() {
		
		System.out.println("Ingrese el monto: ");
		 double monto = entrada.nextDouble();
		 
		 return monto;
	}

	private static void descuento(double monto2) {
		 
	double montoF;
		
		double prom= monto2 / 10 ;
		
		montoF = monto2 - prom;
		
		System.out.println("El monto total es: " + montoF);
	}

	
	
}
