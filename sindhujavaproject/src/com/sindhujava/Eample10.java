package com.sindhujava;

public class Eample10 {
	void method5() {
		method6();
		System.out.println("hello method 5");
	}
	void method6() {
		method7();
		//method4();
		System.out.println("hello method 6");
	}
	void method7() {
		//method1();
		//method4();
		System.out.println("hello method 7");
	}
	
	    static void method1() {
	    	method2();
			
		   System.out.println("hello method1");
	   }
	    static void method2() {
	    	method3();
			
		   System.out.println("hello method2");
	   }
	  static void method3() {
		  method4();
		  
		   System.out.println("hello method3");
	   }
	  static  void method4() {
		  Eample10 np=new Eample10();
		   np.method5();
		   System.out.println("hello method4");
	   }
       public static void main(String[] args) {
    	   method1();
    	  // method2();
		
          System.out.println("main method");
	}

}
