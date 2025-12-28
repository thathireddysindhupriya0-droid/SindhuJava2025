package com.sindhujava;

public class Example8 {
						
	
		int a = 10;
		void hello() {
			System.out.println("Hello Good evening !");
			System.out.println("Hello Good evening !");
			System.out.println("Hello Good evening !");
			System.out.println("****" + Thread.currentThread().getName());
		}
		    public static void  main(String[] args) {
			System.out.println("Hello main method started ");
			System.out.println("Hello main method ");
			System.out.println("Hello main method ");
			// calling a method
//			welcome();
//			Example8 e1= new Example8();
//			e1.hello();
			System.out.println("****" + Thread.currentThread().getName());
			System.out.println("main method ended !!");
		}
		 static void welcome() {
			System.out.println("Welcome to JVM Architecture !");
			System.out.println("Welcome to JVM Architecture !");
			System.out.println("Welcome to JVM Architecture !");
			System.out.println("****" + Thread.currentThread().getName());
		}
	}
	
	
	
	
	
		
		
