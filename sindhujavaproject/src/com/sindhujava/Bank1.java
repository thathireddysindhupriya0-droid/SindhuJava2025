package com.sindhujava;

public class Bank1 {
	static  int accountno=1234;
	int Myaccountno;
	 String accountname;
	  int balance;
	  static int count;
	  
      {
		  count++;
		  Myaccountno=accountno;
		  accountno/=10;
	  
	  }

	public static void main(String[] args) {
		Bank1 b1=new Bank1();
		b1.accountname="sindhu";
		b1.balance=100;
//		count++;

		Bank1 b2=new Bank1();
		b2.accountname="anjali";
		b2.balance=200;
//		count++;

		Bank1 b3=new Bank1();
		b3.accountname="bhavana";
		b3.balance=300;
//		count++;


		System.out.println("account no:"+b1. Myaccountno + "accountname:"+b1.accountname+"balance:"+b1.balance);
		System.out.println("account no:"+b2.Myaccountno + "accountname:"+b2.accountname+"balance:"+b2.balance);
		System.out.println("account no:"+b3.Myaccountno + "accountname:"+b3.accountname+"balance:"+b3.balance);
		 System.out.println("Total Accounts Created: " + count);

	}

}
// task4
