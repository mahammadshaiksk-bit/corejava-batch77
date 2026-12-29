
package com.java8features;

import java.util.Scanner;

interface ThirdLargeNumber {

	int thirdLargest(int[] arr);

}

public class NthLargest {

	public static void main(String[] args) {

		ThirdLargeNumber tl = (int[] a) -> {

			Scanner sc = new Scanner(System.in);

			System.out.println("Enter nth largest number: ");
			int n = sc.nextInt();

			int secmax = Integer.MAX_VALUE;

			for (int i = 0; i < n; i++) {

				int max = Integer.MIN_VALUE;

				for (int j = 0; j < a.length; j++) {

					if (a[j] > max && a[j] < secmax) {
						max = a[j];
					}

				}

				if (max == Integer.MIN_VALUE) {
					return -1;
				}

				secmax = max;

				sc.close();
			}

			return secmax;

		};

		int[] arr = { 10, 80, 20, 40, 50, 80 };

		System.out.println("Nth largest number: " + tl.thirdLargest(arr));

	}

}
