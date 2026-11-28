package practica1;

public class Ejercicio4 {
	
	static class NumeroMultiplicado extends Thread {
		
		// Atributos
		private int numero;
		
		// Constructor
		public NumeroMultiplicado(int numero) {
			this.numero = numero;
		}
		
		@Override
		public void run() {
			for(int i = 1; i <= 10; i++) {
				System.out.println(numero + " x " + i + " = " + (numero * i));
			}
		}
	}
	
	public static void main(String[] args) {
		
		System.out.println("\nP1 - Ejercicio 4");
		System.out.println("==================\n");
		
		NumeroMultiplicado[] tablaMultiplicar = new NumeroMultiplicado[10];
		
		for(int i = 0; i < tablaMultiplicar.length; i++) {
			tablaMultiplicar[i] = new NumeroMultiplicado(i + 1);
		}
		
		for(int i = 0; i < tablaMultiplicar.length; i++) {
			tablaMultiplicar[i].start();
		}
	}
}
