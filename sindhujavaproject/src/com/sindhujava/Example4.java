package com.sindhujava;

public class Example4 {
	
	
	void hello() {
		System.out.println("hello java void method instatnce object");
	}

	public static void main(String[] args) {
		welcome();
		System.out.println("hello main method string args hell java");
		System.out.println("hello main method string args hell java");
		System.out.println("hello main method string args hell java");
		System.out.print("************"+Thread.currentThread().getName());
//		welcome();
		Example4 np= new Example4();
		np.hello();
		
		

	}
	 static void welcome() {
		  System.out.println("static block without  main method and object creaction");
		  System.out.println("static block without  main method and object creaction");
		  System.out.println("static block without  main method and object creaction");
	 }

}
