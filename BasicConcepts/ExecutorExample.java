package com.BasicConcepts;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorExample {
	public static void main(String[] args) {
		ExecutorService executor = Executors.newFixedThreadPool(4);

		for (int i = 1; i <= 10; i++) {
			int num = i;
			executor.submit(() -> {
				System.out.println(factorial(num));
			});
		}
		executor.shutdown();

	}
	
	public static long factorial(int n) {
		try {
		Thread.sleep(2000);
		}catch (InterruptedException e) {}
		
		long fact = 1;
		while(n!=0) {
			fact = fact*n;
			n--;
		}
		return fact;
	}
}
