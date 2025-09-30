package com.OnlineFoodDeliverySystem;

import java.util.LinkedList;
import java.util.Queue;

public class SharedOrderQueue {
	private final Queue<Order> queue = new LinkedList<>();
	private final int capacity;

	public SharedOrderQueue(int capacity) {
		this.capacity = capacity;
	}

	public synchronized void addOrder(Order order) throws InterruptedException {
		while (queue.size() >= capacity) {
			wait();
		}
		queue.add(order);
		notifyAll();
	}

	public synchronized Order takeOrder() throws InterruptedException {
		while (queue.isEmpty()) {
			wait();
		}
		return queue.poll();
	}
}
