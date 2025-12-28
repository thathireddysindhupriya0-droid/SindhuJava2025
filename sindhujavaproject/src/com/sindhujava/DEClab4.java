package com.sindhujava;

import java.util.Scanner;

public class DEClab4 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner s = new Scanner(System.in);
		
		
		System.out.println("enter integer value ");
		int a = s.nextInt();
		char c = (char) a;
		System.out.print("return char value " + c);

		
		System.out.println("enter char value ");
		char d = s.next().charAt(0);
		int b = (int) c;
		System.out.println(" return integer value " + b);

	}

	double welcome(int a) {

//        char c=(char)a;

		return a;

	}

	double welcome(char d) {
//		
//		int a =(int)c;

		return d;
	}

}
