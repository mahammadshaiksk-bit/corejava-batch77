package com.java8features;

interface In2 {
	int add(int i, int j);
}

public class TestJava8Demo2 {

	public static void main(String[] args) {
		In2 a = (c, d) -> {
			int sum = c + d;
			return sum;
		};

		int sum = a.add(100, 200);
		System.out.println("Sum of the two Numbers: " + sum);
	}

}
