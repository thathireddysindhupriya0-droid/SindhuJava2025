package com.sindhujava;

public class Task11 {
	static void hello1() {
		System.out.println("hello static method 1");
	}
	static void hello2() {
		System.out.println("hello static method 2");
	}
	void hello3() {
		System.out.println("hello instance method 1");
	}
	void hello4() {
		System.out.println("hello instance method 4");
	}

	public static void main(String[] args) {
		
         System.out.println("hello maina method ");
	}
	static {
		hello1();
		hello2();
	Task11 t1 = new Task11();
	Task11 t2 = new Task11();
	t1.hello3();
	t1.hello4();
	
//		new Task11().hello3();
//		new Task11().hello4();
	}

}
