package com.sindhujava;

public class Example13 {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finali method");
	
		//super.finalize();
	}

	public static void main(String[] args) {
		System.out.println("main method");
		Example13 e1=new Example13();
		  //System.out.println(e1);
		   Example13 e2=new Example13();
		  // System.out.println(e2);
		   Example13 e3=new Example13();
		  //System.out.println(e3);
		   e1=null;
		   Example13 e4 =new Example13();
		   e1= e4;
		new Example13();
		 System.gc();
		   System.out.println(e1);
		   System.out.println(e2);
		   System.out.println(e3);
		   System.out.println(e4);
		   

	}

}
