package com.sindhujava;

public class My1 {
	static int a;
	String name;
	static void display(){
		//static int c=10;//  static variables not inside method it only belongs to class level not method level
		System.out.println(a);//static variables can be access with  static methods but better to object create
//		System.out.println(name);
//		System.out.println(m1.name);
		 My1 m2 =new My1();
		 System.out.println(m2.name);
	}
	void hello() {
//		static int d=10;//static variables can be access with  instance methods but better to object create
//		My1 m1=new My1();
//		m1.a=10;
		System.out.println(a);
		System.out.println(name);
	}
	

	public static void main(String[] args) {
//		static int b=10;
		System.out.println(a);
//		System.out.println(m1.name);x ) not accessed
		
		display();
		My1 m1=new My1();
		m1.hello();
		
		System.out.println(m1.name);//instance varible accessed with object creaction )
//		My1.a=10;// static variable change  with class name also
		
	}

}
