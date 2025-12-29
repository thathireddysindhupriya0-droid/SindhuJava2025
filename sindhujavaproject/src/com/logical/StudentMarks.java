package com.logical;

import java.util.Scanner;

public class StudentMarks {

	public static void main(String[] args) {
		
		System.out.println("Enter the value:");
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		String s = (a <= 100 & a >= 0)
				? (a <= 100
						& a >= 90)
								? "a"
								: (a < 90 & a >= 80) ? "b"
										: (a < 80 & a >= 70) ? "c"
												: (a < 70 & a >= 50) ? "d" : (a < 50 & a >= 35) ? "cpass" : "fail"
				: "invalid";
		System.out.println(s);

	}

}
