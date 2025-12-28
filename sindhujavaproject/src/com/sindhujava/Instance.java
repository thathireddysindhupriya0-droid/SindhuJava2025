package com.sindhujava;

public class Instance {
            int a = 10;  // Instance variable
		    int b = 20;
		    static{
		//    	System.out.println(a); error
		    	Instance i2=new Instance();
		    	System.out.println(i2.b);
		    	
		    }
		    static void display(){
//		    	System.out.println(b); error no direct instance methods
		    	  Instance i1=new Instance();// we must create object 
		    	   System.out.println(i1.b);
		    	   System.out.println("static method");//  then call instance variable
		    }

		    // Instance block
		    {
		        System.out.println("Inside Instance Block");
		        System.out.println("a = " + a + ", b = " + b); // ✅ direct access
		        a = 15; // ✅ can modify
		    }

		    // Instance method
		    void show() {
		        System.out.println("Inside Instance Method");
		        System.out.println("a = " + a + ", b = " + b); // ✅ direct access
		    }

		    
		    public static void main(String[] args) {
		        Instance e = new Instance();
		        e.show();
		        e.display();
		    }
		}


	