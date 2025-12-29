package com.logical;

import java.util.Scanner;

public class Test4 {

	public static void main(String[] args) {
		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);
		System.out.println("enter btech firstyear &secondyear");
		String year = sc.next();
		switch (year) {
		case "firstyear" ->{ System.out.println("welcome btech 1st year ");
		System.out.println("enter subjects chemistry,physics,m1");
			String sub1 = sc.next();
			
			switch (sub1) {
			case "chemistry" -> System.out.println("helo chemistry ");
			case "physics" -> System.out.println("hello physics ");
			case "m1" -> System.out.println("hello maths ");
			default -> System.out.println("sub not found");
			}
			}

		case "secondyear"->{
			System.out.println("welcome  btech second year ");
			System.out.println("enter 2nd year subjects ss,emtl,m3");
			String sub2=sc.next();
			
			switch(sub2) {
			case "ss"->System.out.println("signals and systems ");
			case "emtl"->System.out.println("elctronics ");
			case"m3"->System.out.println("maths ");
			default->System.out.println("subjects not found ");
			}
		}
		default ->System.out.println(" firstyear and second year not found");
		}
	System.out.println("main method ended");
}}