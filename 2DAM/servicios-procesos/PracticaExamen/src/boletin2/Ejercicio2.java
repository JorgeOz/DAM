package boletin2;

public class Ejercicio2 {

	static class Vector extends Thread {
		
		// Atributos
		private int[] datos;
		private String nombre;
		private int tamanyo;
		private int suma;
		private double media;
		
		// Constructor
		public Vector(int tamanyo, String nombre) {
			this.tamanyo = tamanyo;
			this.nombre = nombre;
			this.suma = 0;
			this.media = 0;
			this.datos = new int[tamanyo];
			
			for(int i = 0; i < datos.length; i++) {
				datos[i] = i;
			}
		}
		
		// Getters
		public int getSuma() {
			return suma;
		}

		public double getMedia() {
			return media;
		}
		
		@Override
		public void run() {
			for(int i = 0; i < datos.length; i++) {
				System.out.println(nombre + ": " + i);
				suma += datos[i];
				media = (double) suma / tamanyo;
			}
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("\nB2 - Ejercicio 2");
		System.out.println("==================\n");
		
		Vector v1 = new Vector(3, "a");
		Vector v2 = new Vector(5, "b");
		
		v1.start();
		v2.start();
		
		v1.join();
		v2.join();
		
		System.out.println("\nSuma: " + v1.getSuma() + "\nMedia: " + v1.getMedia());	
		System.out.println("\nSuma: " + v2.getSuma() + "\nMedia: " + v2.getMedia());
	}
}
