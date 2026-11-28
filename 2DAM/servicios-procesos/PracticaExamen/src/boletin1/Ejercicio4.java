package boletin1;

public class Ejercicio4 {
	
	static class MyThread extends Thread {
		String name;

		public MyThread(String name) {
			this.name = name;
		}

		@Override
		public void run() {
			for (int i = 0; i < 100; i++) {
				System.out.println(this.name + "\t" + i); // --> Primero T1 y luego T2
				// Thread.yield(); // --> Si lo descomentamos se intercalan T1 y T2 (Se mezclan)
			}
		}
	}

	public static void main(String[] args) {
		
		System.out.println("\nB1 - Ejercicio 4");
		System.out.println("==================\n");
		
		MyThread t1 = new MyThread("T 1:");
		MyThread t2 = new MyThread("T 2:");
		
		// t1.setPriority(Thread.MAX_PRIORITY); --> Solo salen los T2
		
		t1.setPriority(Thread.MIN_PRIORITY); 
		t2.setPriority(Thread.MAX_PRIORITY);
		// Solo salen los T1
		
		t1.start();
		t2.start();
	}
}
