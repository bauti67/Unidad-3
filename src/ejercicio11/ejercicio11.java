package ejercicio11;     //gh repo create Unidad-3 --public --source=. --push


import java.util.Scanner;

public class ejercicio11 {
	
	static Scanner entrada = new Scanner (System.in);
	
	static double dinero;
	static char opcion='n';
	static double deposito;
	static double monto;
	
	public static void main(String[] args) {
		
		
		do{
			mostrarMenu();
											
			switch ( opcion ) {
			
			case '1': 
				
				verSaldo();
			
			   break;
				
			case '2': 	
				depositarDinero();
				 			
			    break;
			    
			case '3':
				retirarDinero();
				break;
			    
			case '4': 
				System.out.println("Saliendo");
				break;
				
			default:
				break;
			}
			
		} while (opcion != '4');
	
	}

	private static void verificaFondos() {
		while (  dinero < monto ) {
			 			
			  System.err.println("Saldo insuficiente.");
			  System.out.println("Vuelva a ingresar un monto: ");
			  monto =entrada.nextDouble();
			  
			}
		
	}

	private static void retirarDinero() {
		System.out.println("Monto a retirar: ");
		monto =entrada.nextDouble();
		verificaFondos();
		
		dinero -= monto;
		
		
	}

	private static void depositarDinero() {
		System.out.println("Cuanto desea depositar?: ");
		deposito =entrada.nextDouble();
		System.out.println("Tu dinero se ha depositado.");
		dinero += deposito;
		
		
	}

	private static void verSaldo() {
		System.out.println("Tu saldo actual es de:" + dinero + "$😎");
		
	}

	private static void mostrarMenu() {
		System.out.println("------MENU------");
		System.out.println("Seleccione una opcion: ");	
		System.out.println("1-Ver saldo actual 💰");	
		System.out.println("2-Depositar dinero 📥.");
		System.out.println("3-Retirar dinero 📤.");
		System.out.println("4-Salir🚪.");
		
		opcion = entrada.next().toUpperCase().charAt(0);
	}
	
	

}
