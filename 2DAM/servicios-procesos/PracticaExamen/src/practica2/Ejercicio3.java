package practica2;

import java.util.Random;

public class Ejercicio3 {

	static class HiloEstadisticas extends Thread {
		
		// Atributos
		private int[] numerosAleatorios;
		private int identificador;
		private int maximo;
		private int minimo;
		private int suma;
		private int numerosPares;
		
		// Constructor
		public HiloEstadisticas(int[] numerosAleatorios, int identificador) {
			this.numerosAleatorios = numerosAleatorios;
			this.identificador = identificador;
		}
		
		// Getters
		public int getIdentificador() {
			return identificador;
		}

		public int getMaximo() {
			return maximo;
		}

		public int getMinimo() {
			return minimo;
		}

		public int getSuma() {
			return suma;
		}

		public int getNumerosPares() {
			return numerosPares;
		}
		
		@Override
		public void run() {
			switch(identificador) {
			
			case 1:
				maximo = numerosAleatorios[0];
				for(int i = 0; i < numerosAleatorios.length; i++) {
				    if (numerosAleatorios[i] > maximo) {
				        maximo = numerosAleatorios[i]; // Máximo
				    }
				}
				break;
				
			case 2:
				minimo = numerosAleatorios[0];
				for(int i = 0; i < numerosAleatorios.length; i++) {
				    if (numerosAleatorios[i] < minimo) {
				        minimo = numerosAleatorios[i]; // Mínimo
				    }
				}
				break;
				
			case 3:
				for(int i = 0; i < numerosAleatorios.length; i++) {
					suma += numerosAleatorios[i]; // Suma de todos los números
				}
				break;
				
			case 4:
				for(int i = 0; i < numerosAleatorios.length; i++) {
				    if (numerosAleatorios[i] % 2 == 0) {
				        numerosPares++; // Números pares
				    }
				}
				break;
				
			default:
				System.out.println("Error al indicar una operación.");
				break;
			}
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("\nP2 - Ejercicio 3");
		System.out.println("==================\n");
		
		Random random = new Random();
		
		int[] numerosAleatorios = new int[1000];
		for(int i = 0; i < numerosAleatorios.length; i++) {
			numerosAleatorios[i] = random.nextInt(10001);
		}
		
		HiloEstadisticas h1 = new HiloEstadisticas(numerosAleatorios, 1);
		HiloEstadisticas h2 = new HiloEstadisticas(numerosAleatorios, 2);
		HiloEstadisticas h3 = new HiloEstadisticas(numerosAleatorios, 3);
		HiloEstadisticas h4 = new HiloEstadisticas(numerosAleatorios, 4);
		
		h1.start();
		h2.start();
		h3.start();
		h4.start();
		
		h1.join();
		h2.join();
		h3.join();
		h4.join();
		
		System.out.println("ESTADÍSTICAS\n============");
		System.out.println("Máximo: " + h1.getMaximo());
		System.out.println("Mínimo: " + h2.getMinimo());
		System.out.println("Suma de todos los números: " + h3.getSuma());
		System.out.println("Números pares: " + h4.getNumerosPares());
	}
}
