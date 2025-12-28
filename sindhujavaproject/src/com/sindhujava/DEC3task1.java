package com.sindhujava;
import java.util.Scanner; 
public class DEC3task1 {
	 int  balance=5000;
	
	void checkbalance() {
		System.out.println("check balance= "+balance);
		 
		
	}
	
	void deposite(int amount) {
		
		System.out.println("deposite balance =" +amount);
		balance =balance+amount;
		 System.out.println("total deposite balance ="+balance );
	}
	  void withdraw(int amount1) {
		  System.out.println("withdraw balance =" +amount1);
		  balance =balance-amount1;
		  System.out.println("total withdraw balance ="+balance );
		  
	  }
	
	public static void main(String[] args) {
		  System.out.println("hello main method started");
		  Scanner sc=new Scanner(System.in);
		  System.out.println("enter deposite amount :");
		  int amount =sc.nextInt();
//		  System.out.println("enter withdraw amount: ");
//		  int amount1 =sc.nextInt();
		  
		  DEC3task1 d=new DEC3task1();
		  d.checkbalance();
		  d.deposite(amount);
		  System.out.println("enter withdraw amount: ");
		  int amount1 =sc.nextInt();
		  d.withdraw(amount1);
		 
		 

	}

}
