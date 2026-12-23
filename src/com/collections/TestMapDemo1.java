package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class TestMapDemo1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a String: ");
		String str = sc.nextLine();

		Map<Character, Integer> map = new HashMap<>();

		char[] ch = str.toCharArray();
		for (char c : ch) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}
		}
		System.out.println(map);

		Set<Entry<Character, Integer>> entries = map.entrySet();

		for (Entry<Character, Integer> entry : entries) {
			System.out.println(entry.getKey() + " - > " + entry.getValue());
		}

		sc.close();
	}

}
