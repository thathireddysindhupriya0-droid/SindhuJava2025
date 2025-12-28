package com.sindhujava;

public class Example5 {

		int eid;
		String empName;
		static String orgName;
		  public static void main(String[] args) {
			System.out.println("main method strated ");
			System.out.println(orgName);
			Example5 e1 = new Example5();
			e1.orgName = "Vcube";
			e1.eid = 10;
			e1.empName = "Vinay";
			System.out.println(e1.eid);
			System.out.println(e1.empName);
			System.out.println(orgName);
			System.out.println("2nd object");
			Example5 e2 = new Example5();
//			e2.orgName = "VSS";
			System.out.println(e2.eid);//o
			System.out.println(e2.empName);//null
			System.out.println(orgName);
			Example5 e3 = new Example5();
			System.out.println(e3.eid);
			System.out.println(e3.empName);
			System.out.println(orgName);
			System.out.println("**************");
			Example5 e4 = null;
			e4.orgName= "SSS";
//			e4.eid = 111;
			System.out.println(e4.orgName);//null pointer exception
//System.out.println(e4.eid);// NPE : NullpointerException
		}
	}
