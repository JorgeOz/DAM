package boletin1;

import java.util.Random;

public class Ejercicio3 {

	static class HiloDurmiente extends Thread {

		private int identificador;

		public HiloDurmiente(int identificador) {
			this.identificador = identificador;
		}

		@Override
		public void run() {
			int tiempo = new Random().nextInt(9501) + 500; // entre 500 y 10000

			System.out.println("Hola, soy el hilo " + identificador
					+ " y voy a dormir " + tiempo + " milisegundos");

			try {
				Thread.sleep(tiempo);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			System.out.println("Hola, soy el hilo " + identificador
					+ " y ya me he despertado.");
		}
	}

	public static void main(String[] args) {

		System.out.println("\nB1 - Ejercicio 3");
		System.out.println("==================\n");
		
		// 1. Array de hilos
		HiloDurmiente[] hilos = new HiloDurmiente[5];

		// 2. Crear los hilos con id del 0 al 4
		for (int i = 0; i < hilos.length; i++) {
			hilos[i] = new HiloDurmiente(i);
		}

		// 3. Arrancarlos
		for (int i = 0; i < hilos.length; i++) {
			hilos[i].start();
		}

		// 4. Mensaje del hilo principal
		System.out.println("El hilo principal ha terminado");
	}
}
