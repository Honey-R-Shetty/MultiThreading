package com.BasicConcepts;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableFutureExample {
	public static void main(String[] args) {
		ExecutorService executor = Executors.newSingleThreadExecutor();

		Callable<Integer> task = () -> {
			System.out.println("Task started by " + Thread.currentThread().getName());
			Thread.sleep(2000); 
			return 10 + 20; 
		};

		Future<Integer> future = executor.submit(task);

		System.out.println("Doing other work...");

		try {
			Integer result = future.get();
			System.out.println("Task result: " + result);
		} catch (InterruptedException | ExecutionException e) {
			e.printStackTrace();
		}

		executor.shutdown();
	}
}
