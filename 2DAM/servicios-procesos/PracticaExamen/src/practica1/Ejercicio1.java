package practica1;

public class Ejercicio1 {
	
	static class Contador implements Runnable {
		
		// Atributos
		private String nombre;
		private int numero;
		
		// Constructor
		public Contador(String nombre, int numero) {
			this.nombre = nombre;
			this.numero = numero;
		}
		
		// Getters & Setters
		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public int getNumero() {
			return numero;
		}

		public void setNumero(int numero) {
			this.numero = numero;
		}

		@Override
		public void run() {
			for(int i = 1; i <= numero; i++) {
				System.out.println(nombre + ": " + i);
			}
			
			System.out.println(nombre + " ha terminado");
		}
	}
	
	public static void main(String[] args) {
		
		System.out.println("\nP1 - Ejercicio 1");
		System.out.println("==================\n");
		
		// Instanciamos los hilos
		Thread c1 = new Thread(new Contador("Contador A", 5000));
		Thread c2 = new Thread(new Contador("Contador B", 5000));
		Thread c3 = new Thread(new Contador("Contador C", 5000));
		
		// Iniciamos los hilos
		c1.start();
		c2.start();
		c3.start();
	}
}
