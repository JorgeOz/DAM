package practica1;

import java.util.Random;

public class Ejercicio3 {

	static class Caballo extends Thread {

		// Atributos
		private static final int META = 100;

		private int identificador;
		private int posActual = 0;
		private long tiempoLlegada;

		// Constructor
		public Caballo(int identificador) {
			this.identificador = identificador;
		}

		// Getters
		public int getIdentificador() {
			return identificador;
		}

		public long getTiempoLlegada() {
			return tiempoLlegada;
		}
		
		@Override
		public void run() {
			Random random = new Random();

			while (posActual < META) {
				int metros = random.nextInt(10) + 1;       // 1 a 10
				int tiempo = random.nextInt(401) + 100;    // 100 a 500

				posActual += metros;

				try {
					Thread.sleep(tiempo);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}

				System.out.println("Caballo " + identificador + ": " + posActual + " metros");
			}

			tiempoLlegada = System.currentTimeMillis();
			System.out.println("¡El caballo " + identificador + " ha llegado a la meta!");
		}
	}

	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("\nP1 - Ejercicio 3");
		System.out.println("==================\n");

		Caballo[] caballos = new Caballo[5];
		
		for (int i = 0; i < caballos.length; i++) {
			caballos[i] = new Caballo(i + 1);    // ids del 1 al 5
		}

		for (int i = 0; i < caballos.length; i++) {
			caballos[i].start();
		}
		
		for (int i = 0; i < caballos.length; i++) {
			caballos[i].join();
		}
		
		// Buscar el caballo con el menor tiempo de llegada (el más rápido)
		Caballo caballoGanador = caballos[0];          

		for (int i = 1; i < caballos.length; i++) {
		    if (caballos[i].getTiempoLlegada() < caballoGanador.getTiempoLlegada()) {
		        caballoGanador = caballos[i]; // este es más rápido: nuevo ganador
		    }
		}

		System.out.println("\nEl ganador es el caballo " + caballoGanador.getIdentificador());	
	}
}
