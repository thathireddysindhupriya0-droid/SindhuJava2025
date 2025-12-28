package com.sindhujava;

public class Example3 {
        int clgid;
        String clgname;
        
        static int id;
        static String name;
        static {
        	 System.out.println("static block executed or not");
        	 
        }
        {
        	System.out.print("static block  in static block executed or not");
        }
	public static void main(String[] args) {
		System.out.println("static method and instance method ");
		Example3 e1 =new Example3();
		Example3 e2 = new Example3();
		e1.clgid=10;
		e1.clgname="audisankara";
		System.out.println(e1.clgid);
		System.out.println(e2.clgname);
		e1.id=21;
		e1.name="institute";
		System.out.println(e2.id);
		System.out.print(e2.name);
		
		
		
		

	}

}
