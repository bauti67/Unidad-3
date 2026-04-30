package ejercicio15;

import java.util.Scanner;

public class ejercicio15 {
	
	static Scanner entrada = new Scanner (System.in);

	public static void main(String[] args) {
		
		float nota1 = ingresar();
		float nota2 = ingresar();
		float nota3 = ingresar();
		
		float promedio = funcionCalculo(nota1, nota2, nota3);
		
		String resultado =aprob_Desa(promedio);
		funcionSalida(resultado, promedio);
	}

	private static void funcionSalida(String resultado,float promedio) {
		System.out.println("--------INFORME FINAL--------");
		System.out.println("Tu promedio es: " + promedio);
		System.out.println(resultado);
	}

	private static String aprob_Desa (float promedio) {
	if (promedio >= 6) {
		  	  boolean aprobDesap = true;
		  	  return "APROBADO";
	  }else {
		  boolean aprobDesap = false;
		  return "DESAPROBADO";
	  }
		
	}

	private static float funcionCalculo (float nota1, float nota2, float nota3 ) {

		float prom= nota1 + nota2 + nota3;
		 float resulatdo = prom / 3;
		 return resulatdo; 
	}

	private static float ingresar() {

		System.out.println("Ingrese una nota: ");
		float primeraNota = entrada.nextFloat();
		
		return primeraNota;
		
	}
	  
}
