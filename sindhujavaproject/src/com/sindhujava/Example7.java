package com.sindhujava;

public class Example7 {
	
	
	int a=10;
	void hello() {
		System.out.print("hello");
		System.out.print("hello");
		System.out.print("hello");
		
		
		
		
	}

	public static void main(String[] args) {
		System.out.print("hello1");
		System.out.print("hello1");
		System.out.print("hello1");
		welcome();
		

	}
	static void welcome() {
		System.out.print("hello method");
		System.out.print("hello static method");
		System.out.print("hello static method");
		Example7 e1=new Example7();
	
		  e1.hello();
		  System.out.println(e1.a);
		  e1.a=20;
		  System.out.println(e1.a);
		  
		
		
	}
	static {
		System.out.print("hello6");
		System.out.print("hello6");
		System.out.print("hello6");
	}

}
