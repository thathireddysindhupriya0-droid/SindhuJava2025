package com.sindhujava;

public class Cricket {
	int jno;
	String name;
    // static variable
	static int countryid;
	static String countryname;
	public static void main(String[] args) {
		Cricket msd = new Cricket();
		countryid = 21;
		countryname =" hyderabad";
		msd.jno= 20;
		msd.name= "nothing";
		System.out.println("hello, HOW are YOU");
		System.out.println( "countryname:"+countryname);
		System.out.println("countryid:"+countryid);
		System.out.println(msd.jno);
		System.out.println(msd.name);
		

	}

}
