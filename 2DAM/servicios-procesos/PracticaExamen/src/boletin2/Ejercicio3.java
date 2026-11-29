package boletin2;

public class Ejercicio3 {

	static class Hilo extends Thread {
		
		// Atributos
		private int identificador;
		
		// Constructor
		public Hilo(int identificador) {
			this.identificador = identificador;
		}
		
		@Override
		public void run() {
			if(identificador == 1) {
				for(int i = 1; i <= 5; i++) {
					System.out.println(i);
				}
				System.out.println("Primer hilo finalizado.\n");
			} else {
				for(int i = 6; i <= 10; i++) {
					System.out.println(i);
				}
				System.out.println("Segundo hilo finalizado.\n");
			}
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("\nB2 - Ejercicio 3");
		System.out.println("==================\n");
		
		Hilo h1 = new Hilo(1);
		Hilo h2 = new Hilo(2);
		
		h1.start();
		h2.start();
		
		h1.join();
		h2.join();
		
		System.out.println("Los hilos han finalizado!");
	}
}
