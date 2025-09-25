package com.BasicConcepts;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class ReentrantExample {
	private final Lock lock = new ReentrantLock();

	public void outerMethod() {
		lock.lock();
		try {
			System.out.println("Outer Method");
			innerMethod();
		} finally {
			lock.unlock();
		}
	}

	private void innerMethod() {
		lock.lock();
		try {
			System.out.println("Inner Method");
		} finally {
			lock.unlock();
		}

	}
}

public class DeadLock {
	public static void main(String[] args) {
		ReentrantExample lock = new ReentrantExample();
		lock.outerMethod();
	}
}
