package com.sindhujava;

import java.util.Scanner;

abstract class Exam4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the marks ");
		int marks = sc.nextInt();
		String eligible = (marks >= 40) ? "pass" : "fail";
		System.out.println(eligible);
         System.out.println(" enter Attendance details ");
		 int attendance =sc.nextInt();
//		 String Percent =(attendance>=75)?" you can enter your examscore": "soryy your not eligible";
		System.out.println("enter exampscore ");
		 int examscore=sc.nextInt();
//		 
//		String totalscore=(examscore>=60)?"y r eligible scholarship":"y r no beacuse y r exm score is ";
//		 String eligible1=(attendance>=75&& examscore>=60)?"eligibl for scholarship":"not eligible for scholarship";
//        System.out.println(eligible1);
		
		if(attendance>=75&& examscore>=60) {
			System.out.println("eligible for scholarship");
			
		}
		else {
			System.out.println("not eligible for scholarship");
		}
	}

}