package com.OnlineFoodDeliverySystem;

public class Order {
	public final int id;
	public final String item;
	public final double price;
	public final int priority;

	public Order(int id, String item, double price, int priority) {
		this.id = id;
		this.item = item;
		this.price = price;
		this.priority = priority;
	}

	@Override
	public String toString() {
		return "Order [id=" + id + ", item=" + item + ", price=" + price + ", priority=" + priority + "]";
	}

}
