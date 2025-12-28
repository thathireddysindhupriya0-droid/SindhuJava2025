package com.sindhujava;

public class Constructor {
	int sid;
	String sname;
	 double sal;

	Constructor(int i, String s) {
		System.out.println("1st object in parameterized");
		sid = i;
		sname = s;
	}

	Constructor(int sid, String sname, double sal) {
		System.out.println("2st object in parameterized");
		this.sid = sid;
		this.sname = sname;
		this.sal = sal;

	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Constructor c = new Constructor(1, "xyz");
		c.hello();
		Constructor c1 = new Constructor(2, "zyx", 10000);
		c1.hello();
		System.out.println("main method ended");

	}

	void hello() {
		System.out.println(sid);
		System.out.println(sname);
		System.out.println(sal);
	}
}
