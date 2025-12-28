package com.sindhujava;

public class Copy123 {
	int sid;
	String sname;
	String branch;

	 Copy123(int sid,String sname) {
		this.sid=sid;
		this.sname=sname;

	}
	 Copy123(Copy123 c,String branch){
		 this.sid=c.sid;
		 this.sid++;
		 this.sname="bhavana";
		 this.branch=branch;
	 }

	public static void main(String[] args) {
		System.out.println("main method started");
		Copy123 c1 = new Copy123(101,"sindhu");
		c1.show();
        Copy123 c2=new Copy123(  c1,"ece");
        c2.show();
	}

	void show() {
		System.out.println(sid);
		System.out.println(sname);
		System.out.println(branch);
	}
}
