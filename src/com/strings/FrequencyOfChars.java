package com.strings;

public class FrequencyOfChars{
	public static void main(String[] args) {
		String str = "banana";
		for(int i=0;i<str.length();i++) {
			int count =0;
			boolean isVisited = false;
			for(int j = i-1;j>=0;j--) {
				if(str.charAt(j) == str.charAt(i)) {
					isVisited = true;
					break;
				}
			}
			if(!isVisited) {
				for(int j=0;j<str.length();j++) {
					if(str.charAt(j) == str.charAt(i)) {
						count++;
					}
				}
				System.out.println(str.charAt(i)+" = "+count);
			}
			
		}
	}
}