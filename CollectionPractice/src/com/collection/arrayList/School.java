package com.collection.arrayList;

import java.util.ArrayList;

public class School {

	public static void m1() {
		ArrayList<Student> al = new ArrayList<Student>();
		Student s1 = new Student(101, "John", "Java");
		Student s2 = new Student(102, "Johney", "Python");

		al.add(s1);
		al.add(s2);
		al.add(new Student(103, "Jorden", "Testing"));
		al.add(new Student(104, "Joby", "c++"));
		System.out.println(al);
	}
	public static void main(String[] args) {
		m1();
	}
}
