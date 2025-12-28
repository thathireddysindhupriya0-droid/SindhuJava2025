package com.sindhujava;

public class Example15 {
	static int accno= 1234;               //static int accno=1234;  
	static  int count;
     int no;
     int balance;
     String name;
     {
		 
		 count++;
		 accno/=10;
	 }
     void show() {
    	 System.out.println(no+""+name+""+balance);
     }
	 

	public static void main(String[] args) {
		Example15 e1=new Example15();
		e1.show();

	}

}
