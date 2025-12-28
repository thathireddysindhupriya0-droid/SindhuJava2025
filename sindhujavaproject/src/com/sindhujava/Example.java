package com.sindhujava;

 class Example {
	 static {
		 System.out.println("static block1");
	 }
	 {
        System.out.println("instance block");
        }
        static {
        	System.out.print("static block2");
        }
public static void main(String[] args) {
	System.out.println("main method");
	Example e1= new Example();
	Example e2= new Example();
		

	}

}
