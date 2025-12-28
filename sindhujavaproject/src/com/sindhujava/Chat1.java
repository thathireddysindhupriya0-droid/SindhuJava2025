package com.sindhujava;

public class Chat1 {
	String name;
	int a;
	
	
	
       Chat1(int a){
    	     a=10;
//    	     System.out.println(a);
       }
       public static void main (String []args) {
    	   
    	   System.out.println("hello main method started");
    	   Chat1 c=new Chat1(100);
    	   System.out.println(c.a);
    	   System.out.println(c.name);
       }
       }