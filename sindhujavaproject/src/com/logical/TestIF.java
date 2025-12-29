package com.logical;
//import java.util.Scanner;
 import java.io.BufferedReader;
 import java.io.InputStreamReader;
public class TestIF {

	public static void main(String[] args) {
		System.out.println("main method started");
		BufferedReader b = new BufferedReader(new InputStreamReader(System.in));
		
//		Scanner sc =new Scanner(System.in);
		String a =b.read();
		System.out.println(a);
		
		System.out.println("enter  number");
		int c=b.nextInt();
		System.out.println(c);
		

	}

}