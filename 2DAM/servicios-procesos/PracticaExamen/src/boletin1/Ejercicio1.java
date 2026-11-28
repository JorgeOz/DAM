package boletin1;

public class Ejercicio1 {
	
	static class HiloHolaYAdios extends Thread {
		
		// Atributos
		private int identificador;

		// Constructor
		public HiloHolaYAdios(int identificador) {
			this.identificador = identificador;
		}
		
		@Override
		public void run() {
			for(int i = 1; i <= 3; i++) {
				if(identificador == 1) {
					System.out.println("Hola");
				} else {
					System.out.println("Adiós");
				}
			}
		}
	}
	
	public static void main(String[] args) {
		
		System.out.println("\nB1 - Ejercicio 1");
		System.out.println("==================\n");
		
		// Instanciamos los hilos con Thread()
		HiloHolaYAdios h1 = new HiloHolaYAdios(1);
		HiloHolaYAdios h2 = new HiloHolaYAdios(2);
		
		// Iniciamos los hilos
		h1.start();
		h2.start();
	}
}
