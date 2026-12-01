package practica2;

import java.util.Random;

public class Ejercicio5 {
	
	static class Caracol extends Thread {
		
		// Atributos
		private static final int META = 100;
		
		private int identificador;
		private int distanciaAleatoria;
		private int progreso = 0;
		long llegadaMeta;
		
		// Constructor
		public Caracol(int identificador) {
			this.identificador = identificador;
		}
		
		// Getters
		public int getIdentificador() {
			return identificador;
		}

		public int getDistanciaAleatoria() {
			return distanciaAleatoria;
		}

		public int getProgreso() {
			return progreso;
		}
		
		public long getLlegadaMeta() {
			return llegadaMeta;
		}

		@Override
		public void run() {
			Random random = new Random();
			
			while(progreso < META) {
				distanciaAleatoria = random.nextInt(1, 11);
				progreso += distanciaAleatoria;
				
				try {
					Thread.sleep(100);
				} catch(InterruptedException e) {
					e.printStackTrace();
				}
				
				System.out.println("Caracol " + identificador + " --> DR: " + progreso + " metros");
			}
			
			llegadaMeta = System.currentTimeMillis();
			
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("\nP2 - Ejercicio 5");
		System.out.println("==================\n");
		
		long inicio, fin, total;
		
		// Caracoles guardados en Array
		Caracol[] caracoles = new Caracol[5];
		
		// Creando los caracoles
		for(int i = 0; i < caracoles.length; i++) {
			caracoles[i] = new Caracol(i + 1);
		}
		
		// Inicia el cronómetro
		inicio = System.currentTimeMillis();
		
		// Iniciando los caracoles
		for(int i = 0; i < caracoles.length; i++) {
			caracoles[i].start();
		}
		
		// Esperando a que terminen los caracoles antes de acabar el programa
		for(int i = 0; i < caracoles.length; i++) {
			caracoles[i].join();
		}
		
		// Cálculo de tiempos
		System.out.println("\n===============================\nTIEMPOS FINALES DE CADA CARACOL\n===============================");
		for(int i = 0; i < caracoles.length; i++) {
			fin = caracoles[i].getLlegadaMeta();
			total = fin - inicio;
			
			System.out.println("CARACOL: " + caracoles[i].getIdentificador() + " --> " + "Tiempo de llegada: " + total + " ms");
		}
		
		// Buscar el caracol ganador (el más rápido)
		Caracol caracolGanador = caracoles[0];          

		for (int i = 1; i < caracoles.length; i++) {
		    if (caracoles[i].getLlegadaMeta() < caracolGanador.getLlegadaMeta()) {
		        caracolGanador = caracoles[i]; // este es más rápido: nuevo ganador
		    }
		}

		System.out.println("\nEl ganador es el caracol " + caracolGanador.getIdentificador() + "!");	
	}
}
