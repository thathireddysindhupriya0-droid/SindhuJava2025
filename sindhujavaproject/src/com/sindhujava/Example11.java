package com.sindhujava;

public class Example11 {
	static  Example11 t= new Example11();
	
	static int s=10;
	static String name = "sindhu";
	int a=2;
	String idname="hello";
	static {
		System.out.println("hello static block started");//2
		
	}
	
	{
		System.out.println("instance block started");//1
		
	}
	

	public static void main(String[] args) {
		System.out.println("main method");//3
		Example11 t1= new Example11();
		//t1.hello();
		welcome();
		

	}
	 static void welcome() {
		 System.out.println("static method started");//5
		  }
	 void hello() {
		 System.out.print("instance method started");//4
	 }

}
