package com.sindhujava;

public class Datatypes1 {
	
          byte b = 30;
//          double d = b;  // ✅ automatic
           short s=(byte)b;
           int i=(short) b;
           double d=34.567809;
           char c1= (char)d;
           char c='g';

public static void main (String [] args) {
	Datatypes1 d =new Datatypes1();
	System.out.println(d.b);
//	System.out.println(d.b);
	System.out.println(d.s);
	System.out.println(d.i);
	System.out.println(d.d);
	System.out.println(d.c);
	System.out.println(d.c1);
	
}
}