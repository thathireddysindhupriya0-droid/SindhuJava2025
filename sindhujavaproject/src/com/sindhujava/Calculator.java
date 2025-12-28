package com.sindhujava;

public class Calculator {
	 int num1=10;      //instance
	 static int num2 =30;  //static
	 
	 void sum() {
		 System.out.print("sum="+(num1+num2));
	 }
	 static  void multify() {
		 System.out.println("multify="+(num2*5));
		 
	 }

	public static void main(String[] args) {
		Calculator e1= new Calculator();
		Calculator e2= new Calculator();
		e2.num1=20;
		e1.sum();
		e1.multify();
		

	}

}
