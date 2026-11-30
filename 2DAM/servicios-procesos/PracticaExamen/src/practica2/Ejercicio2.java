package practica2;

public class Ejercicio2 {

	static class HiloProcesador extends Thread {
		
		// Atributos
		private int[] numeros;
		private int inicio;
		private int fin;
		private int sumaParcial;
		
		// Constructor
		public HiloProcesador(int[] numeros, int inicio, int fin) {
			this.numeros = numeros;
			this.inicio = inicio;
			this.fin = fin;
		}
		
		// Getters
		public int getSumaParcial() {
			return sumaParcial;
		}
		
		@Override
		public void run() {
			for(int i = inicio; i <= fin; i++) {
				sumaParcial += numeros[i];
			}
			System.out.println(Thread.currentThread().getName() + ": " + sumaParcial);
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("\nP2 - Ejercicio 2");
		System.out.println("==================\n");
		
		int[] almacenNumeros = new int[100];
		int sumaTotal;
		
		for(int i = 0; i < almacenNumeros.length; i++) {
			almacenNumeros[i] = i + 1;
		}
		
		HiloProcesador h1 = new HiloProcesador(almacenNumeros, 0, 24);
		h1.setName("Hilo 1");
		HiloProcesador h2 = new HiloProcesador(almacenNumeros, 25, 49);
		h2.setName("Hilo 2");
		HiloProcesador h3 = new HiloProcesador(almacenNumeros, 50, 74);
		h3.setName("Hilo 3");
		HiloProcesador h4 = new HiloProcesador(almacenNumeros, 75, 99);
		h4.setName("Hilo 4");
		
		h1.start();
		h2.start();
		h3.start();
		h4.start();
		
		h1.join();
		h2.join();
		h3.join();
		h4.join();
		
		sumaTotal = h1.getSumaParcial() + h2.getSumaParcial() + h3.getSumaParcial() + h4.getSumaParcial();
		System.out.println("Suma total: " + sumaTotal);
	}
}
