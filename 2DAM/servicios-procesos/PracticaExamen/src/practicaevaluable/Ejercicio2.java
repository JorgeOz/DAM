package practicaevaluable;

public class Ejercicio2 {
	
	static class Pizzero implements Runnable {

		// Atributos
		private String nombre;
		private int pizzasARealizar;
		
		// Constructor
		public Pizzero(String nombre, int pizzasARealizar) {
			this.nombre = nombre;
			this.pizzasARealizar = pizzasARealizar;
		}
		
		// Getters
		public String getNombre() {
			return nombre;
		}

		public int getPizzasARealizar() {
			return pizzasARealizar;
		}
		
		@Override
		public void run() {
			for(int i = 1; i <= pizzasARealizar; i++) {
				try {
					Thread.sleep(300);
				} catch(InterruptedException e) {
					e.printStackTrace();
				}
				
				System.out.println(nombre + " lleva " + i + "/" + pizzasARealizar + " pizzas");
			}
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("\nPRÁCTICA EVALUABLE - Ejercicio 2");
		System.out.println("==================================\n");
	
		int totalPizzas;
		long inicio, fin, tiempoTotal;
		
		Pizzero p1 = new Pizzero("Marco", 4);
		Pizzero p2 = new Pizzero("Lucía", 6);
		Pizzero p3 = new Pizzero("Paolo", 3);
		
		Thread h1 = new Thread(p1);
		Thread h2 = new Thread(p2);
		Thread h3 = new Thread(p3);
		
		inicio = System.currentTimeMillis();
		
		h1.start();
		h2.start();
		h3.start();
		
		h1.join();
		h2.join();
		h3.join();
		
		fin = System.currentTimeMillis();
		tiempoTotal = fin - inicio;
		
		System.out.println("\nRESULTADOS DE LOS PIZZEROS\n===========================");
		System.out.println(p1.getNombre() + " ha realizado: " + p1.getPizzasARealizar() + " pizzas");
		System.out.println(p2.getNombre() + " ha realizado: " + p2.getPizzasARealizar() + " pizzas");
		System.out.println(p3.getNombre() + " ha realizado: " + p3.getPizzasARealizar() + " pizzas");
		
		totalPizzas = p1.getPizzasARealizar() + p2.getPizzasARealizar() + p3.getPizzasARealizar();
		System.out.println("\nTotal de pizzas realizadas: " + totalPizzas);
		
		Pizzero[] pizzeros = {p1, p2, p3};
		Pizzero mejorPizzero = pizzeros[0];
		for(int i = 0; i < pizzeros.length; i++) {
			if(pizzeros[i].getPizzasARealizar() > mejorPizzero.getPizzasARealizar()) {
				mejorPizzero = pizzeros[i];
			}
		}
		System.out.println("Pizzero que hizo más pizzas: " + mejorPizzero.getNombre());
		
		System.out.println("Tiempo total del proceso: " + tiempoTotal + " ms");
	}
}
