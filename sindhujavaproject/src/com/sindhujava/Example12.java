package com.sindhujava;

public class Example12 {
//	static  Example12 t= new Example12();
//	static int a =10;
	  int a =50;
	static {
//		System.out.print(a);
//		a=20;
		System.out.println("static block");
	}

	public static void main(String[] args) {
		//a=30;
		System.out.println(a);
		System.out.println("main method");
	}
	
	{
		
		System.out.println(a);
		System.out.println("instance block");
	}
}
