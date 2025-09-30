package com.OnlineFoodDeliverySystem;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

public class MainSimulation {

	public static volatile boolean running = true;
	public static AtomicInteger totalDeliveries = new AtomicInteger(0);

	public static void main(String[] args) throws Exception {

		// Shared resources
		SharedOrderQueue queue = new SharedOrderQueue(5);
		ReentrantLock bikeLock = new ReentrantLock();
		ReentrantLock helmetLock = new ReentrantLock();

		// Create orders
		List<Order> orders = new ArrayList<>();
		for (int i = 1; i <= 10; i++) {
			orders.add(new Order(i, "Item" + i, 100 + i, (i % 10) + 1));
		}

		// Start Restaurant Threads
		ThreadGroup restaurantGroup = new ThreadGroup("Restaurants");
		Restaurant r1 = new Restaurant(restaurantGroup, "Resto-1", queue, orders.subList(0, 4));
		Restaurant r2 = new Restaurant(restaurantGroup, "Resto-2", queue, orders.subList(4, 7));
		Restaurant r3 = new Restaurant(restaurantGroup, "Resto-3", queue, orders.subList(7, 10));

		r1.start();
		r2.start();
		r3.start();

		// Start Delivery Threads using ExecutorService
		ExecutorService deliveryPool = Executors.newFixedThreadPool(3);
		deliveryPool.execute(new DeliveryAgent("Agent-1", queue, bikeLock, helmetLock));
		deliveryPool.execute(new DeliveryAgent("Agent-2", queue, bikeLock, helmetLock));
		deliveryPool.execute(new DeliveryAgent("Agent-3", queue, bikeLock, helmetLock));

		// Calculate prices using Callable & Future
		ExecutorService priceExec = Executors.newFixedThreadPool(3);
		List<Future<Double>> futures = orders.stream().map(o -> priceExec.submit(new PriceCalculator(o)))
				.collect(Collectors.toList());

		double totalRevenue = 0;
		for (Future<Double> f : futures) {
			double price = f.get();
			totalRevenue += price;
			System.out.printf("[Price] Order calculated: $%.2f%n", price);
		}
		System.out.println("\n*** Total Revenue ***");
		System.out.printf("$%.2f%n", totalRevenue);

		// Parallel Streams: High Priority Revenue
		double highPriorityRevenue = orders.parallelStream().filter(o -> o.priority >= 8).mapToDouble(o -> o.price)
				.sum();
		System.out.println("High Priority Revenue (Parallel Stream): $" + highPriorityRevenue);

		// CompletableFuture: Async fetch
		CompletableFuture<String> user = CompletableFuture.supplyAsync(() -> {
			sleepConsole(500);
			return "User Info";
		});
		CompletableFuture<String> menu = CompletableFuture.supplyAsync(() -> {
			sleepConsole(700);
			return "Menu Info";
		});
		CompletableFuture<String> payment = CompletableFuture.supplyAsync(() -> {
			sleepConsole(600);
			return "Payment Info";
		});

		CompletableFuture.allOf(user, menu, payment).join();
		System.out.println("\n*** Async Fetch Completed ***");
		System.out.println(user.get() + ", " + menu.get() + ", " + payment.get());

		// Start Daemon Thread
		AutoSaveDaemon daemon = new AutoSaveDaemon();
		daemon.setDaemon(true);
		daemon.start();

		// Wait for Restaurants to finish
		r1.join();
		r2.join();
		r3.join();

		// Allow deliveries for a short time, then shutdown
		Thread.sleep(3000);
		deliveryPool.shutdownNow();
		priceExec.shutdown();

		System.out.println("\n*** Simulation Finished Successfully ***");
	}

	// Utility to sleep with exception handling
	private static void sleepConsole(long ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
		}
	}
}
