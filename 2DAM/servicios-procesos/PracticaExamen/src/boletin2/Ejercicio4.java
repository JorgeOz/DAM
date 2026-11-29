package boletin2;

public class Ejercicio4 {

	static class SumaIndependiente extends Thread {
		
		// Atributos
		private int identificador;
		private int resultado = 0;
		
		// Constructor
		public SumaIndependiente(int identificador) {
			this.identificador = identificador;
		}
		
		// Getters
		public int getResultado() {
			return resultado;
		}
		
		@Override
		public void run() {
			if(identificador == 1) {
				for(int i = 1; i <= 100; i++) {
					resultado += i;
				}
				System.out.println("Primer hilo finalizado.\n");
			} else {
				for(int i = 101; i <= 200; i++) {
					resultado += i;
				}
				System.out.println("Segundo hilo finalizado.\n");
			}
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("\nB2 - Ejercicio 4");
		System.out.println("==================\n");
		
		int total;
		
		SumaIndependiente s1 = new SumaIndependiente(1);
		SumaIndependiente s2 = new SumaIndependiente(2);
		
		s1.start();
		s2.start();
		
		s1.join();
		s2.join();
		
		total = s1.getResultado() + s2.getResultado();
		System.out.println("Suma total: " + total);
	}
}
