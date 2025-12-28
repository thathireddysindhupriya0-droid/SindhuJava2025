package com.sindhujava;
//import java.math.BigInteger;

public class Week4task9 {
	char c ='a';
	char c1 ='A';
//	char c2 = '!';
	int i=(int)c;
//	int i2=(int)c2;
	byte b=(byte)c1;
	short s=(short)c;
	float f=(int)c;
	 int i1=(int)2147483648l;
	long L1 =(long)9223372036854775807L;
	long L2 =(short)9223372036854775807l;//-9,223,372,036,854,775,808 to 9,223,372,036,854,775,807.
//	long L3=9223372036854775809L;
//	BigInteger L4 = new BigInteger("9223372036854775809");
      float f1 =10.09876f;
      float f2 =984765;
      float f3=9223372036854775807l;
      float f4 =9223372036854775.8071f;
      float f5=1000000000000098566.4f;
      float f6= (int)1236457898f;
      double d =922337203685477587l;
      double d1 =(char) 9223372036854775807123456778899997554321.345678654324234567890876543456756d;
      char c2 ='d';
      char c3 =(int)'3';
      char c5 = '/';
      char c4=' ';
      int i2= 'a';
      byte b1='b';
      short s1='c';
      long l1='d';
      boolean b00=true;
      char c6= 125;
      
	public static void main(String[] args) {
		Week4task9 w=new Week4task9();
//		BigInteger L3 = new BigInteger("9223372036854775809");
		System.out.println(w.c);
		System.out.println(w.i);
		System.out.println(w.b);
		System.out.println(w.i2);
		System.out.println(w.s);
		System.out.println(w.f);
		System.out.println("int value store int "  +w.i1);
		System.out.println("long value print "  +w.L1);
		System.out.println("long value   stored char value "  +w.L2);
		System.out.print("float means floating points="+w.f1);
		System.out.print(" why floate stores int values i did not mention f but its print why"+w.f2);
		System.out.print(" why floate stores int values"+w.f5);
		System.out.print(" why double work without d"+w.d);
		System.out.print(" why double store thats much numbers why "+w.d1);
		System.out.println("char in int c3 "  +w.c3);
		System.out.println("char value  "  +w.c5);
		System.out.println("char value c4"  +w.c4);
		System.out.println("char value c4"  +w.c2);
		System.out.println("int i2 a or not"  +w.i2);
		System.out.println("char value in long i2 a or not"  +w.l1);
		
		System.out.println("short s1 in char "  +w.s1);
		System.out.println("byte s1 in char "  +w.b1);
		System.out.println("char c6 after 127 "  +w.c6);
	}

}
