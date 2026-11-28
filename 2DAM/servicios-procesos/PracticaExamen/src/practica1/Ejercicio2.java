package practica1;

public class Ejercicio2 {
	
	static class Hilo extends Thread {
		
		@Override
		public void run() {
			System.out.println(Thread.currentThread().getName());
		}
	}
	
	public static void main(String[] args) {
		
		System.out.println("\nP1 - Ejercicio 2");
		System.out.println("==================\n");
		
		Hilo h1 = new Hilo();
		h1.run();
		// Muestra 'main' porque llama a la método run() directamente y no está creando un hilo aparte
		
		Hilo h2 = new Hilo();
		h2.setName("Trabajador");
		h2.start();
		// Muestra 'Trabajador' porque crea un hilo nuevo y es ese hilo el que ejecuta run()
		
		System.out.println(Thread.currentThread().getName());
		// Muestra 'main' porque el hilo principal se llama main por defecto.
	}
}
