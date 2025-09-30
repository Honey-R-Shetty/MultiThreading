package com.OnlineFoodDeliverySystem;

import java.util.List;

public class Restaurant extends Thread {
	private final SharedOrderQueue queue;
	private final List<Order> menuOrders;

	public Restaurant(ThreadGroup group, String name, SharedOrderQueue queue, List<Order> menuOrders) {
		super(group, name);
		this.queue = queue;
		this.menuOrders = menuOrders;
	}

	@Override
	public void run() {
		try {
			for (Order order : menuOrders) {
				Thread.sleep(200); 
				queue.addOrder(order);
				System.out.println(getName() + " prepared " + order + " | State: " + getState());
			}
		} catch (InterruptedException e) {
			System.out.println(getName() + " interrupted");
		}
	}
}
