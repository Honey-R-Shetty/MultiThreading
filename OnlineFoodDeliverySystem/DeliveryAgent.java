package com.OnlineFoodDeliverySystem;

import java.util.concurrent.locks.ReentrantLock;

public class DeliveryAgent implements Runnable {
	private final SharedOrderQueue queue;
	private final String name;
	private final ReentrantLock bikeLock, helmetLock;

	public DeliveryAgent(String name, SharedOrderQueue queue, ReentrantLock bikeLock, ReentrantLock helmetLock) {
		this.name = name;
		this.queue = queue;
		this.bikeLock = bikeLock;
		this.helmetLock = helmetLock;
	}

	@Override
	public void run() {
		try {
			while (true) {
				Order order = queue.takeOrder();
				bikeLock.lock();
				helmetLock.lock();
				try {
					System.out.println(name + " delivering " + order);
					Thread.sleep(200);
				} finally {
					bikeLock.unlock();
					helmetLock.unlock();
					Thread.yield();
				}
			}
		} catch (InterruptedException e) {
			System.out.println(name + " interrupted");
		}
	}
}
