package com.sindhujava;

import java.math.BigInteger;
import java.math.BigDecimal;

public class Datatype3 {
	String s="navya";//scp string literal object
	String s1=new String("navya1"); // string object  heap 
	 
	BigInteger bi=new BigInteger("2344555567888888845688");
	BigInteger bi1=new BigInteger("2344555567888888845688");
	BigDecimal bd=new BigDecimal(123345465787908765.987654324567894);
	BigDecimal bd1=new BigDecimal("123345465787908765.987654324567894");
	
	
	Integer i=new Integer("12345678");
	Character c;
	Boolean boo;


public static void main (String [] args) {
	 Datatype3 d=new  Datatype3 ();
	 System.out.println(d.s);
	 System.out.println(d.s1);
	 //Big integer
	 System.out.println("Big INTEGER");
	 System.out.println(d.bi);
	 System.out.println(d.bi1);
	 System.out.println(d.bi.add(d.bi1));
	 System.out.println(d.bi.subtract(d.bi1));
	 System.out.println(d.bi.divide(d.bi1));
	 System.out.println(d.bi.multiply(d.bi1));
	 //Big decimal
	 System.out.println("Big DECIMAL FUN");
	 
	 System.out.println(d.bd);
	 System.out.println(d.bd1);
	 System.out.println(d.bd.add(d.bd1));
	 System.out.println(d.bd.subtract(d.bd1));
	 System.out.println(d.bd.divide(d.bd1));
	 System.out.println(d.bd.multiply(d.bd1));
	 System.out.println(d.bd.remainder(d.bd1));
	 
	 
	  System.out.println(d.i);
	 System.out.println(d.c);
	 System.out.println(d.boo);
	
}
}
