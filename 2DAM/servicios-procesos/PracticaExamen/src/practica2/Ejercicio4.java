package practica2;

public class Ejercicio4 {
	
	static class HiloTarea extends Thread {
		
		// Atributos
		private String tarea;
		private int identificador;
		
		// Constructor
		public HiloTarea(String tarea, int identificador) {
			this.tarea = tarea;
			this.identificador = identificador;
		}
		
		@Override
		public void run() {
			
			try {
				Thread.sleep(2000);
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
			
			System.out.println(Thread.currentThread().getName());
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("\nP2 - Ejercicio 4");
		System.out.println("==================\n");
		
		long total;
		
		// VERSIÓN A
		long inicio = System.currentTimeMillis();
		
		HiloTarea h1A = new HiloTarea("Deberes", 1);
		h1A.setName("Hilo1A");
		HiloTarea h2A = new HiloTarea("Gym", 2);
		h2A.setName("Hilo2A");
		HiloTarea h3A = new HiloTarea("CoC", 3);
		h3A.setName("Hilo3A");
		
		h1A.run();
		h2A.run();
		h3A.run();
		
		long fin = System.currentTimeMillis();
		
		total = fin - inicio;
		System.out.println("Versión A" + " --> Tiempo total: " + total + "ms");
		
		// VERSIÓN B
		inicio = System.currentTimeMillis();
		
		HiloTarea h1B = new HiloTarea("Deberes", 1);
		h1B.setName("Hilo1B");
		HiloTarea h2B = new HiloTarea("Gym", 2);
		h2B.setName("Hilo2B");
		HiloTarea h3B = new HiloTarea("CoC", 3);
		h3B.setName("Hilo3B");
		
		h1B.start();
		h1B.join();
		
		h2B.start();
		h2B.join();
		
		h3B.start();
		h3B.join();
		
		fin = System.currentTimeMillis();
		
		total = fin - inicio;
		System.out.println("Versión B" + " --> Tiempo total: " + total + "ms");
		
		// VERSIÓN C
		inicio = System.currentTimeMillis();
		
		HiloTarea h1C = new HiloTarea("Deberes", 1);
		h1C.setName("Hilo1C");
		HiloTarea h2C = new HiloTarea("Gym", 2);
		h2C.setName("Hilo2C");
		HiloTarea h3C = new HiloTarea("CoC", 3);
		h3C.setName("Hilo3C");
		
		h1C.start();
		h2C.start();
		h3C.start();
		
		h1C.join();
		h2C.join();
		h3C.join();
		
		fin = System.currentTimeMillis();
		
		total = fin - inicio;
		System.out.println("Versión C" + " --> Tiempo total: " + total + "ms");
	}
}
