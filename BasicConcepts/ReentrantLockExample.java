package com.BasicConcepts;

import java.util.concurrent.locks.ReentrantLock;

class Counters {
	int count = 0;
	ReentrantLock lock = new ReentrantLock();

	public void increment() {
		lock.lock();
		try {
			count++;
			System.out.println(Thread.currentThread().getName() + " count: " + count);
		} finally {
			lock.unlock();
		}
	}
}

class ReentrantThread extends Thread {
	Counters counter;

	public ReentrantThread(Counters counter) {
		this.counter = counter;
	}

	public void run() {
		for (int i = 0; i < 5; i++) {
			counter.increment();
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
			}
		}
	}
}

public class ReentrantLockExample {
	public static void main(String[] args) throws InterruptedException {
		Counters counter = new Counters();
		ReentrantThread t1 = new ReentrantThread(counter);
		ReentrantThread t2 = new ReentrantThread(counter);

		t1.start();
		t2.start();

		t1.join();
		t2.join();

		System.out.println("Final count: " + counter.count);
	}
}
