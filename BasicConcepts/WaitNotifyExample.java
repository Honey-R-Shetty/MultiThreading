package com.BasicConcepts;

class SharedResource {
	private boolean available = false;

	public synchronized void produce() {
		while (available) { 
			try {
				wait();
			} catch (InterruptedException e) {
			}
		}
		System.out.println("Produced an item");
		available = true;
		notify();
	}

	public synchronized void consume() {
		while (!available) { 
			try {
				wait();
			} catch (InterruptedException e) {
			}
		}
		System.out.println("Consumed an item");
		available = false;
		notify(); 
	}
}

class Producer extends Thread {
	SharedResource resource;

	Producer(SharedResource resource) {
		this.resource = resource;
	}

	public void run() {
		for (int i = 0; i < 5; i++) {
			resource.produce();
			try {
				Thread.sleep(200);
			} catch (InterruptedException e) {
			}
		}
	}
}

class Consumer extends Thread {
	SharedResource resource;

	Consumer(SharedResource resource) {
		this.resource = resource;
	}

	public void run() {
		for (int i = 0; i < 5; i++) {
			resource.consume();
			try {
				Thread.sleep(300);
			} catch (InterruptedException e) {
			}
		}
	}
}

public class WaitNotifyExample {
	public static void main(String[] args) {
		SharedResource resource = new SharedResource();
		Producer producer = new Producer(resource);
		Consumer consumer = new Consumer(resource);

		producer.start();
		consumer.start();
	}
}
