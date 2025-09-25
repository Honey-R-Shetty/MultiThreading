package com.BasicConcepts;

import java.util.Arrays;
import java.util.List;

public class ParallelStreamExample {
	public static void main(String[] args) {
		List<String> names = Arrays.asList("A", "B", "C", "D", "E");

		System.out.println("Sequential Stream:");
		names.stream().forEach(System.out::println);

		System.out.println("\nParallel Stream:");
		names.parallelStream().forEach(System.out::println);
	}
}
