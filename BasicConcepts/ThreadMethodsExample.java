package com.BasicConcepts;

class ThreadMethods extends Thread {
	String name;

	ThreadMethods(String name) {
		this.name = name;
	}

	public void run() {
		for (int i = 1; i <= 5; i++) {
			System.out.println(name + " running: " + i);

			try {
				Thread.sleep(300);
			} catch (InterruptedException e) {
				System.out.println(name + " interrupted...");
			}

			if (i == 3) {
				System.out.println(name + " yielding...");
				Thread.yield(); 
			}
		}
		System.out.println(name + " finished");
	}
}

public class ThreadMethodsExample {
	public static void main(String[] args) throws InterruptedException {
		ThreadMethods t1 = new ThreadMethods("T1");
		ThreadMethods t2 = new ThreadMethods("T2");
		t1.start();
		t2.start();
		
		t2.interrupt();

		t1.join();
		t2.join();

		System.out.println("Main thread finished");
	}
}
