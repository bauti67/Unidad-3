package ejercicio14;

import java.util.Scanner;

public class ejercicio14 {

	static Scanner entrada = new Scanner (System.in);

	public static void main(String[] args) {
		double monto2 = ingresarMonto();
		 costo(monto2);
		 
		 
	}

	private static double ingresarMonto() {
		
		System.out.println("Ingrese el monto: ");
		 double monto = entrada.nextDouble();
		 
		 return monto;
	}

	private static void costo(double monto2) {
		 
	double montoF = 0;
		
		double prom= monto2 / 10 ;
		
		montoF = monto2 - prom;
		System.out.println(montoF);
	}

}
