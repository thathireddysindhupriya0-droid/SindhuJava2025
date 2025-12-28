package com.sindhujava;

public class Example6 {
//	   static Example6 np= new Example6();
	 public static void main(String[] args) {
		 Example6 np= new Example6();
		 System.out.println("main method");
		// Example6 np= new Example6();
		
	 }
	
		{
		//Example6 np1= new Example6();
			 System.out.println("instance   method");
 //Example6 np= new Example6();
		 }
		 //static block
	
		 static {
			 //Example6 np= new Example6();
			 System.out.println("static block");
			 Example6 np= new Example6();
		 }

		 
		 
	 }


