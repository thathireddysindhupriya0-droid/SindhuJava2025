package com.sindhujava;

public class Instance1 {
	
	    int x = 10; // instance variable
	    static int y = 20; // static variable

	    {
	        System.out.println("Instance Block: x = " + x); // ✅
	        System.out.println("Instance Block: y = " + y); // ✅
	    }

	    static {
	        // System.out.println(x); // ❌ Error
	        System.out.println("Static Block: y = " + y); // ✅
	    }

	    void show() {
	        System.out.println("Instance Method: x = " + x); // ✅
	        System.out.println("Instance Method: y = " + y); // ✅
	    }

	    static void display() {
	        // System.out.println(x); // ❌ Error
	        System.out.println("Static Method: y = " + y); // ✅
	    }

	    public static void main(String[] args) {
	       Instance1 d = new Instance1();
	        d.show();
	        display();
	    }
	}



