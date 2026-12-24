package com.java8features;

interface In3 {
	boolean isPalindrome(String name);
}

public class IsPalindrome {
	public static void main(String[] args) {
		In3 i = (myName) -> {
			String name = myName;
			String str = "";
			for (int j = myName.length() - 1; j >= 0; j--) {
				str += myName.charAt(j);
			}
			if (name.equals(str)) {
				return true;
			}
			return false;
		};

		boolean status = i.isPalindrome("madam");
		if (status) {
			System.out.println("Given string is Palindrome");
		} else {
			System.out.println("not a palindrome");
		}
	}
}