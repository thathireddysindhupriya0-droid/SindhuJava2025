package com.logical;
import java.util.Scanner;
public class LogicStatements {

	public static void main(String[] args) {
		
          System.out.println("main method started ");
          Scanner sc=new Scanner (System.in);
          
          System.out.println("enter your age ");
          int age = sc.nextInt();
          
          
          if (age<0) {
        	  System.out.println("print  child age between 0 and 5  ");}
        	  else if ( age<=5 & age >10) {
        		  System.out.println("else if print between 5 to 10 ages ");
        	  }
        	  else if (age >12) {
        		  System.out.println("print between 12 and 15");
        	  }
//          }
//        	  else if ( age<=5 & age >10) {
//        		  System.out.println("else if print between 5 to 10 ages ");
//        	  }
//        	  else if (age >12 || age <=15) {
//        		  System.out.println("print between 12 and 15");
//        	  }
//          
          else {
        	  System.out.println("nothing of age ");
          }
	}

}
