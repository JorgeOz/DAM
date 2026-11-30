package practica2;

public class Ejercicio1 {

	static class Descarga extends Thread {
		
		// Atributos
		private String nombre;
		private int tiempoDescarga;
		
		// Constructor
		public Descarga(String nombre, int tiempoDescarga) {
			this.nombre = nombre;
			this.tiempoDescarga = tiempoDescarga;
		}
		
		// Getters
		public String getNombre() {
			return nombre;
		}
		
		public int getTiempoDescarga() {
			return tiempoDescarga;
		}

		@Override
		public void run() {
			System.out.println("Comienza la descarga del " + nombre);
			
			try {
				Thread.sleep(tiempoDescarga); 
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
			
			System.out.println("La descarga del " + nombre + " ha finalizado.");
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("\nP2 - Ejercicio 1");
		System.out.println("==================\n");
		
		Descarga a1 = new Descarga("Archivo 1", 3000);
		Descarga a2 = new Descarga("Archivo 2", 2000);
		Descarga a3 = new Descarga("Archivo 3", 4000);
		
		a1.start();
		a2.start();
		a3.start();
		
		a1.join();
		a2.join();
		a3.join();
		
		System.out.println("\nTodas las descargas han finalizado.");
	}
}
