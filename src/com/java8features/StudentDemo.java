package com.java8features;

import java.util.Date;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

class Student {
	String name;
	double marks;

	public Student(String name, double marks) {
		this.name = name;
		this.marks = marks;
	}
}

public class StudentDemo {

	public static void main(String[] args) {

		Student s1 = new Student("Naman Dhir", 97);
		Student s2 = new Student("Vaibhav", 99);
		Student s3 = new Student("Shami", 55);
		Student s4 = new Student("Kohli", 88);
		Student s5 = new Student("Dhundhar", 78);
		Student s6 = new Student("Padikkal", 29);

		Function<Student, String> f = (st) -> {
			String grade = "";
			if (st.marks > 90 && st.marks < 101) {
				grade = "A";
			} else if (st.marks > 80) {
				grade = "B";
			} else if (st.marks > 70) {
				grade = "C";
			} else if (st.marks > 60) {
				grade = "D";
			} else if (st.marks > 35) {
				grade = "E";
			} else {
				grade = "Fail";
			}
			return grade;
		};

		Supplier<Date> s = () -> {
			return new Date();
		};

		Predicate<Student> p = (st) -> st.marks > 79;
		Consumer<Student> c = (st) -> {
			System.out.println(st.name);
			System.out.println(st.marks);
			System.out.println("Grade: " + f.apply(st));
			System.out.println("Date: " + s.get());
			System.out.println("***********************");
		};

		Student[] students = { s1, s2, s3, s4, s5, s6 };
		for (Student student : students) {
			if (p.test(student)) {
				c.accept(student);

			}
		}
	}

}
