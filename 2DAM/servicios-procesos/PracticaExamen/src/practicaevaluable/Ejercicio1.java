package practicaevaluable;

import java.util.Random;

public class Ejercicio1 {

	static class Buscador implements Runnable {

		// Atributos
		private static final int NUMERO = 42;

		private int[] numeros;
		private int inicio;
		private int fin;
		private int contador = 0;
		private int posicion = -1;   // -1 = "no he encontrado ninguno"

		// Constructor
		public Buscador(int[] numeros, int inicio, int fin) {
			this.numeros = numeros;
			this.inicio = inicio;
			this.fin = fin;
		}

		// Getters
		public int getContador() {
			return contador;
		}

		public int getPosicion() {
			return posicion;
		}

		@Override
		public void run() {
			for (int i = inicio; i < fin; i++) {
				if (numeros[i] == NUMERO) {
					contador++;
					if (posicion == -1) {   // solo guardo la primera aparición
						posicion = i;
					}
				}
			}
		}
	}

	public static void main(String[] args) throws InterruptedException {

		System.out.println("\nPRÁCTICA EVALUABLE - Ejercicio 1");
		System.out.println("==================================\n");
		
		Random random = new Random();

		// Array de 2000 enteros entre 1 y 100
		int[] numeros = new int[2000];
		for (int i = 0; i < numeros.length; i++) {
			numeros[i] = random.nextInt(100) + 1;
		}

		// 4 zonas sin huecos ni solapes (fin excluido)
		Buscador b1 = new Buscador(numeros, 0, 500);
		Buscador b2 = new Buscador(numeros, 500, 1000);
		Buscador b3 = new Buscador(numeros, 1000, 1500);
		Buscador b4 = new Buscador(numeros, 1500, 2000);

		Thread h1 = new Thread(b1, "Hilo 1");
		Thread h2 = new Thread(b2, "Hilo 2");
		Thread h3 = new Thread(b3, "Hilo 3");
		Thread h4 = new Thread(b4, "Hilo 4");

		// Arrancar los 4 hilos
		h1.start();
		h2.start();
		h3.start();
		h4.start();

		// Esperar a que terminen
		h1.join();
		h2.join();
		h3.join();
		h4.join();

		// Total de apariciones
		int total = b1.getContador() + b2.getContador()
				+ b3.getContador() + b4.getContador();

		// Primera posición global
		int primera = -1;
		Buscador[] buscadores = { b1, b2, b3, b4 };

		for (int i = 0; i < buscadores.length; i++) {
			if (primera == -1 && buscadores[i].getPosicion() != -1) {
				primera = buscadores[i].getPosicion();
			}
		}

		// Resultado
		if (total == 0) {
			System.out.println("El 42 no aparece en el array");
		} else {
			System.out.println("El 42 aparece " + total + " veces");
			System.out.println("Primera posición: " + primera);
		}
	}
}