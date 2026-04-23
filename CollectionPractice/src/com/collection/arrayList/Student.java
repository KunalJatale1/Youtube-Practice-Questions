package com.collection.arrayList;

public class Student {
int id;
String name;
String subject;
public Student(int id, String name, String subject) {
	super();
	this.id = id;
	this.name = name;
	this.subject = subject;
}
@Override
public String toString() {
	return "[id=" + id + ", name=" + name + ", subject=" + subject + "] \n";
}

}
