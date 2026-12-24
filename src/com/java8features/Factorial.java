package com.java8features;

interface Intro {
	int factorial(int a);
}

public class Factorial {
	public static void main(String[] args) {
		Intro i = (n) -> {
			int fact = 1;
			for (int j = 1; j <= n; j++) {
				fact *= j;
			}
			return fact;
		};

		int factorial = i.factorial(4);
		System.out.println("factorial of given Number: " + factorial);
	}
}