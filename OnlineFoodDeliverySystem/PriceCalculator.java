package com.OnlineFoodDeliverySystem;

import java.util.concurrent.Callable;

public class PriceCalculator implements Callable<Double> {
	private final Order order;

	public PriceCalculator(Order order) {
		this.order = order;
	}

	@Override
	public Double call() throws Exception {
		Thread.sleep(100); 
		double discount = order.priority >= 8 ? 0.2 : 0.05;
		return order.price * (1 - discount);
	}
}
