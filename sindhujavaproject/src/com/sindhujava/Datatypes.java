package com.sindhujava;

public class Datatypes {
	int a=996359561;
	int a1 =996656920;
	byte b=127;
	byte b1=-125;//-128 to 127
	short s=32687;
	short s1=-32687;              
	void display() {
		a=a/a1;
		b=(byte)(b+b1);
		s=(byte)(s-s1);
		s1=(byte)(s1*b);
		a1=b1+a;
		
		System.out.print(a);
		
		System.out.println(b);
		System.out.print(s);
		System.out.println(s1);
		System.out.println(a1);
	}

	public static void main(String[] args) {
		Datatypes d =new Datatypes();
		d.display();
	
      
	}

}
