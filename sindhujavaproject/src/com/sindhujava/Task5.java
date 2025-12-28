package com.sindhujava;

public class Task5 {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("final method");
		
	}

	public static void main(String[] args) {
		Task5 t1 = new Task5();
		Task5 t2 = new Task5();
		Task5 t3 = new Task5();
		Task5 t4 = new Task5();
		Task5 t5 = new Task5();
//        t1=null;
//        t2=t3;
        new Task5();
        System.gc();
        System.out.println(t1);
       System.out.println(t2);
        System.out.println(t3);
        System.out.println(t4);
        System.out.println(t5);
		
		
		

	}

}
