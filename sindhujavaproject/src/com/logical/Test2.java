package com.logical;
import java.util.Scanner;
public class Test2 {

	public static void main(String[] args) {
		System.out.println("enter number ");
		Scanner sc=new Scanner(System.in);
		int a= sc.nextInt();
		

	
	if(a>18&a<=25) {
		System.out.println(" young");
		System.out.println("enter age ");
		a=sc.nextInt();
		
		if(a<18&a>=0) {
			
			System.out.println("well come child ");
		}
		else {
			System.out.println(" u r  not child right ");
		}
		
	}
	else {
		System.out.println("sorry your not young  ");
	}
	System.out.println("main method ended");	
	}
	
}
