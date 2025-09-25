package com.BasicConcepts;


class DaemonTask extends Thread {
	public void run() {
		while (true) {
			System.out.println("Daemon thread running in background...");
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
			}
		}
	}
}

public class SimpleDaemon {
	public static void main(String[] args) {
		DaemonTask d = new DaemonTask();
		d.setDaemon(true); 
		d.start();

		System.out.println("Main thread is running...");
		try {
			Thread.sleep(2000); 
		} catch (InterruptedException e) {
		}
		System.out.println("Main thread finished");
	}
}
