package com.sindhujava;

class Person {
	String name;

	Person() {
		System.out.println("no arg constructor");

	}
	Person(String  name){
		System.out.println("parameterized constructor");
		
	}

	public static void main(String []args) {
		Person a=new Person();
	}
}