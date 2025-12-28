package com.sindhujava;

import java.util.Scanner;

public class December3 {

	public static void main(String[] args) {
		System.out.println("hello main method strted:");
		Scanner sc= new Scanner(System.in);
        System.out.println("enter first name:");
         String nm=sc.next();
         System.out.println("enter last name:");
         String ln=sc.next();
         System.out.println("enter user age:");
         int age = sc.nextInt();
         System.out.println("enter user phone number:");
              long phone =sc.nextLong();
              
              System.out.println("enter user weight :");
                double weight =sc.nextDouble();
                
                System.out.println("enter user gender ");
                    char gd=sc.next().charAt(0);
                    
                    System.out.println("enter user height ");
                    
                      float hi =sc.nextFloat();
                      
                      
                     System.out.print("enter user active in class or not ");
                       boolean act =sc.nextBoolean();
                       System.out.println("enter student current city:");
                       String cityname =sc.next();
                       
                       System.out.println("enter city pincode:");
                       int pincode=sc.nextInt();
                       System.out.println("enter a number ");
                       int a=sc.nextInt();
                       System.out.println("enter number B");
                       int b=sc.nextInt();
          December3 d=new December3();
           d.getname(nm,ln);
           d.getage(age);
           d.getphone(phone);
           d.studentweight(weight);
           d.studentgender(gd);
           d.studentheight(hi);
           d.studentactive(act);
           d.studentcurrentadress(cityname,pincode);
           d.addnumber(a,b);
           d.subnumber(a,b);
           d.mulnumber(a,b);
           d.divnumber(a,b);

           
           d.modulusnumber(a,b);

         System.out.println("main method ended");
	}

	void getname(String fName,String lname) {
    	 
    	     System.out.println(" user name :" +fName +" "+lname);
     }

	void getage(int age) {

		System.out.println(" user age :" + age);
	}
	void getphone(long num) {
		System.out.println("user phone number :"+num);
	}

	void studentweight(double weight) {
		System.out.println("User weight "+weight);
	}
	void studentgender(char g ) {
		System.out.println("user gender :"+g);
	}
	void studentheight (float hei) {
		
		System.out.println("user height: " +hei);
	}
	void studentactive(boolean act) {
		
		System.out.println("user attended class daily or not :"+ act);
	}
	void studentcurrentadress(String city,int pincode) {
		System.out.println("user current address "  +city +" "+pincode);
	}
	void  addnumber(int a,int b) {
		System.out.println("add two numbers:"+(a+b));
		
	}
	void  subnumber(int a,int b) {
		System.out.println("sub two numbers:"+(a-b));
		
	}
	void  mulnumber(int a,int b) {
		System.out.println("multwo numbers:"+(a*b));
		
	}
	void  divnumber(int a,int b) {
		System.out.println("division two numbers:"+(a/b));
		
	}
	void modulusnumber(int a,int b) {
		System.out.println("modulus two numbers:"+(a%b));
		
	}
}


