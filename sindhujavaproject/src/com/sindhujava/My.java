package com.sindhujava;

public class My {

	static int a=100;
       int b=1;
//	public static void main (String[] args) {
//		My m1 =new My();
//		My m2 =null;
//		m1.b=200;
//		System.out.println(m2.a);
//	}
//}


static void hello() {
	a=a+10;
	My m2 =new My();
//	m2.b=m2.b+1;
	System.out.println(a);
	System.out.println(m2.b);
	System.out.println("hello static method");
}
void display() {
	a=a+20;
	b=b+2;
	System.out.println(a);
	System.out.println(b);
	
}
 public static void main (String[] args)	{
	 My m1 =new My();
		My m2 =new My();
		hello();
		m1.display();
		
	 
 }
}
