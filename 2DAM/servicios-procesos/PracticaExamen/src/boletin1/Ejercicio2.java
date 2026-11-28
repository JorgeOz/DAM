package boletin1;

import java.awt.Frame;

public class Ejercicio2 {
	
	static class HiloHolaYAdios extends Frame implements Runnable {
		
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
		
		System.out.println("\nB1 - Ejercicio 2");
		System.out.println("==================\n");
		
		// Instanciamos los hilos con Runnable()
		HiloHolaYAdios hola = new HiloHolaYAdios(1);	// --> Thread h1 = new Thread(new HiloHolaYAdios(1)); (Otra forma más rápida)
		Thread h1 = new Thread(hola);
		HiloHolaYAdios adios = new HiloHolaYAdios(2);	// --> Thread h2 = new Thread(new HiloHolaYAdios(2));
		Thread h2 = new Thread(adios);
		
		// Iniciamos los hilos
		h1.start();
		h2.start();
	}
}
