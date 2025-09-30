package com.BasicConcepts;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchExample {
	public static void main(String[] args) throws InterruptedException {
		int totalTasks = 3;
		CountDownLatch latch = new CountDownLatch(totalTasks);

		// Worker threads
		for (int i = 1; i <= totalTasks; i++) {
			new Thread(() -> {
				try {
					System.out.println(Thread.currentThread().getName() + " is working...");
					Thread.sleep(1000); // simulate work
					System.out.println(Thread.currentThread().getName() + " finished work");
				} catch (InterruptedException e) {
					e.printStackTrace();
				} finally {
					latch.countDown(); // task done
				}
			}, "Worker-" + i).start();
		}

		// Main thread waits for workers
		System.out.println("Main thread waiting for workers to finish...");
		latch.await(); // waits until count = 0
		System.out.println("All workers finished. Main thread continues.");
	}
}
