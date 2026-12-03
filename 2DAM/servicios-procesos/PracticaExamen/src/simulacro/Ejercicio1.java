package simulacro;

import java.util.Random;

public class Ejercicio1 {

	static class HiloMeteorologo implements Runnable {

		// Atributos
		private int identificador;
		private int inicio;
		private int fin;
		private int[] temperaturas;
		private int diasDeCalor = 0;
		private int primeraPosicion = -1;
		private int temperaturaMaxima;

		// Constructor
		public HiloMeteorologo(int identificador, int[] temperaturas, int inicio, int fin) {
			this.identificador = identificador;
			this.temperaturas = temperaturas;
			this.inicio = inicio;
			this.fin = fin;
		}

		// Getters
		public int getIdentificador() {
			return identificador;
		}

		public int getDiasDeCalor() {
			return diasDeCalor;
		}

		public int getPrimeraPosicion() {
			return primeraPosicion;
		}

		public int getTemperaturaMaxima() {
			return temperaturaMaxima;
		}

		@Override
		public void run() {
			temperaturaMaxima = temperaturas[inicio];          // ANTES del bucle, con el primero de SU zona

			for (int i = inicio; i < fin; i++) {
				if (temperaturas[i] > 30) {                    // "superior a 30", no == 30
					diasDeCalor++;
					if (primeraPosicion == -1) {               // solo la primera vez
						primeraPosicion = i;
					}
				}

				if (temperaturas[i] > temperaturaMaxima) {     // solo se actualiza si es mayor
					temperaturaMaxima = temperaturas[i];
				}
			}
		}
	}

	public static void main(String[] args) throws InterruptedException {

		System.out.println("\nSIMULACRO - Ejercicio 1");
		System.out.println("==========================\n");

		Random random = new Random();
		int[] temperaturas = new int[1200];

		// Temperaturas aleatorias entre -10 y 40
		for (int i = 0; i < temperaturas.length; i++) {
			temperaturas[i] = random.nextInt(51) - 10;
		}

		HiloMeteorologo h1 = new HiloMeteorologo(1, temperaturas, 0, 300);
		HiloMeteorologo h2 = new HiloMeteorologo(2, temperaturas, 300, 600);
		HiloMeteorologo h3 = new HiloMeteorologo(3, temperaturas, 600, 900);
		HiloMeteorologo h4 = new HiloMeteorologo(4, temperaturas, 900, 1200);

		Thread hilo1 = new Thread(h1, "Hilo 1");
		Thread hilo2 = new Thread(h2, "Hilo 2");
		Thread hilo3 = new Thread(h3, "Hilo 3");
		Thread hilo4 = new Thread(h4, "Hilo 4");

		long inicio = System.currentTimeMillis();

		hilo1.start();
		hilo2.start();
		hilo3.start();
		hilo4.start();

		hilo1.join();
		hilo2.join();
		hilo3.join();
		hilo4.join();

		long tiempoTotal = System.currentTimeMillis() - inicio;

		HiloMeteorologo[] zonas = { h1, h2, h3, h4 };

		// Resultados
		System.out.println("RESULTADOS DE LA ESTACIÓN METEOROLÓGICA");
		System.out.println("=======================================");

		for (int i = 0; i < zonas.length; i++) {
			System.out.println("Días de calor de la zona " + zonas[i].getIdentificador()
					+ ": " + zonas[i].getDiasDeCalor());
		}

		int totalDiasDeCalor = 0;
		for (int i = 0; i < zonas.length; i++) {
			totalDiasDeCalor += zonas[i].getDiasDeCalor();
		}

		if (totalDiasDeCalor == 0) {
			System.out.println("\nNo hay ningún día de calor");
		} else {
			System.out.println("\nDías de calor en total: " + totalDiasDeCalor);

			// Primera posición global (las zonas están en orden)
			int primera = -1;
			for (int i = 0; i < zonas.length; i++) {
				if (primera == -1 && zonas[i].getPrimeraPosicion() != -1) {
					primera = zonas[i].getPrimeraPosicion();
				}
			}
			System.out.println("Primera posición con más de 30 grados: " + primera);
		}

		// Temperatura máxima global y su zona (variable distinta a la anterior)
		HiloMeteorologo zonaMasCalurosa = zonas[0];
		for (int i = 1; i < zonas.length; i++) {
			if (zonas[i].getTemperaturaMaxima() > zonaMasCalurosa.getTemperaturaMaxima()) {
				zonaMasCalurosa = zonas[i];
			}
		}
		System.out.println("Temperatura máxima: " + zonaMasCalurosa.getTemperaturaMaxima()
				+ " (zona " + zonaMasCalurosa.getIdentificador() + ")");

		System.out.println("Tiempo total de análisis: " + tiempoTotal + " ms");
	}
}