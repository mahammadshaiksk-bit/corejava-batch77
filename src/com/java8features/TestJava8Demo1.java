package com.java8features;

interface In1{
	void hello();
}

public class TestJava8Demo1{
	
	public static void main(String[] args) {
		In1 i = () -> System.out.println("hello");
		i.hello();
	}
	
}
