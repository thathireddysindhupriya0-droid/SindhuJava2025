package com.sindhujava;

public class December2 {
	
	 String CompanyName="KSP bank" ;
	 double insurence=500;
	  double amount=1500;
	  void welcome() {
		  System.out.println("welocme  to company name "+CompanyName);
	  }
	  double insurence() {
		  return insurence;
	  }
	  double dailyrate() {
		  return amount;
	 
	  }
	  double baseamount(double days) {
		  return dailyrate()*days;
	  }
	  double totalamount(double d) {
		  return baseamount(d)+insurence;
	  }
	public static void main(String[] args) {
		
		December2 d =new December2();
		d.welcome(); 
		double v=d.totalamount(12);
		System.out.println("the total amount==" +v);
		

	}
	}
	  
     
    	 
    	 
    	 
     


