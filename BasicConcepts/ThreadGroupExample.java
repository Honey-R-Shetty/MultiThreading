package com.BasicConcepts;

public class ThreadGroupExample {
	public static void main(String[] args) {
		ThreadGroup group = new ThreadGroup("MyThreadGroup");

		Thread t1 = new Thread(group, () -> {
			System.out.println("Thread 1 running");
		}, "T1");

		Thread t2 = new Thread(group, () -> {
			System.out.println("Thread 2 running");
		}, "T2");

		t1.start();
		t2.start();

		System.out.println("Active threads in group: " + group.activeCount());
		group.list();
	}
}
