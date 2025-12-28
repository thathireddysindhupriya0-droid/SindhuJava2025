package com.sindhujava;

import java.util.Scanner;

public class Dec1 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("main method started");
//		Scanner sc = new Scanner(System.in);
		Dec1 d = new Dec1();
		double s = d.empsalary();
		double a = d.empbonus();
		System.out.println("  total salary " + (s + a));

		System.out.println("main method ended");
	}

	static double empsalary() {
//		Scanner sc = new Scanner(System.in);
		System.out.println("enter salary =");
		double salary = sc.nextDouble();
		return salary;
	}

	static double empbonus() {
//		Scanner sc = new Scanner(System.in);
		System.out.println("enter bonus=");
		double bonus = sc.nextDouble();
		return bonus;
	}
}
