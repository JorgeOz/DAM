package practicaevaluable;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

public class Ejercicio3 {

	static class Corredor extends Thread {

		// Atributos
		private static final int META = 200;

		private int numeroCorredor;
		private int metrosAcumulados = 0;
		private long instanteLlegada;

		// Constructor
		public Corredor(int numeroCorredor) {
			this.numeroCorredor = numeroCorredor;
		}

		// Getters
		public int getNumeroCorredor() {
			return numeroCorredor;
		}

		public long getInstanteLlegada() {
			return instanteLlegada;
		}

		@Override
		public void run() {
			Random random = new Random();

			while (metrosAcumulados < META) {
				int paso = random.nextInt(16) + 5;          // 5 a 20 metros
				int descanso = random.nextInt(151) + 50;    // 50 a 200 ms

				metrosAcumulados += paso;

				System.out.println("Corredor " + numeroCorredor + ": " + metrosAcumulados + " metros");

				try {
					Thread.sleep(descanso);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}

			instanteLlegada = System.currentTimeMillis();
			System.out.println("¡El corredor " + numeroCorredor + " ha llegado a la meta!");
		}
	}

	public static void main(String[] args) throws InterruptedException {

		System.out.println("\nPRÁCTICA EVALUABLE - Ejercicio 3");
		System.out.println("==================================\n");

		// Array de corredores
		Corredor[] corredores = new Corredor[6];
		for (int i = 0; i < corredores.length; i++) {
			corredores[i] = new Corredor(i + 1);
		}

		// Salida: instante común para todos
		long inicio = System.currentTimeMillis();

		for (int i = 0; i < corredores.length; i++) {
			corredores[i].start();
		}

		for (int i = 0; i < corredores.length; i++) {
			corredores[i].join();
		}

		// Ordenar de menor a mayor instante de llegada
		Arrays.sort(corredores, Comparator.comparingLong(Corredor::getInstanteLlegada));

		// Clasificación final
		System.out.println("\nCLASIFICACIÓN FINAL");
		System.out.println("===================");
		for (int i = 0; i < corredores.length; i++) {
			long tiempoFinal = corredores[i].getInstanteLlegada() - inicio;
			System.out.println((i + 1) + "º - Corredor " + corredores[i].getNumeroCorredor()
					+ ": " + tiempoFinal + " ms");
		}

		// Ganador
		System.out.println("\nEl ganador es el corredor " + corredores[0].getNumeroCorredor());
	}
}
