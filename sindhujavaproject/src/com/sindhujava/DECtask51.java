package com.sindhujava;
import java.util.Scanner;
public class DECtask51 {
	 static int account= 212;
	static double balance = 10000;
	 static double i=0.05;
	 static int d=2;
	
       
	public static void main(String[] args) {
		System.out.println(" ABC bank dveloping an online banking system ");
		System.out.println("created account number ="+account);
		System.out.println("check total balance =" + balance);
		Scanner sc=new Scanner(System.in);
		System.out.println("enter deposite money =");
		int a=sc.nextInt();
		balance =balance+a;
		System.out.println("deposite amount= "+(balance));
		System.out.println("enter withdraw money =");
		int b=sc.nextInt();
		balance=balance-b;
		System.out.println("withdraw money="+balance);
		System.out.println("enter interest i =");
		double i= sc.nextDouble();
		
		System.out.println("enter time years t =");
		
		int y=sc.nextInt();
		 double si=balance*i*y;
		 
		System.out.println("calculate interest ="+(si));
		System.out.println("interestand totala balance "+(balance+si));
		DECtask51 d=new DECtask51();
		//System.out.println("deposite amount= "+a);
		double F=d.Deposite(a);
		
		double f=d.withdraw(b);
		
		double g=d.calculateInterest(i, y);
		
		
	}

	double Deposite(int a) {
		balance=balance+a;
		//System.out.println("deposite amount= "+balance);
		return a;

	}
	double withdraw(int a) {
		balance=balance-a;
		//System.out.println("withdraw money="+balance);
		return a;
	}
	double calculateInterest(double rate,int year) {
		double interest=balance*rate*year;
		
		//System.out.println("calculate interest ="+balance);
		return interest;
	}

}
