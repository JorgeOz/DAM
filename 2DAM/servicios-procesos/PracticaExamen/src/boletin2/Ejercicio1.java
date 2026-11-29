package boletin2;

public class Ejercicio1 {
	
	static class Sumador extends Thread {
		
		// Atributos
		private int resultado = 0;
		
		// Getters
		public int getResultado() {
			return resultado;
		}
		
		@Override
		public void run() {
			for(int i = 1; i <= 5; i++) {
				resultado += i;
				System.out.println("Hilo: sumo " + i);
				
				try {
					Thread.sleep(300);
				} catch(InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("\nB2 - Ejercicio 1");
		System.out.println("==================\n");
		
		Sumador sumador = new Sumador();
		sumador.start();
		sumador.join();
		
		System.out.println("\n" + Thread.currentThread().getName().toUpperCase() + ": el resultado es " + sumador.getResultado());
	}
}
