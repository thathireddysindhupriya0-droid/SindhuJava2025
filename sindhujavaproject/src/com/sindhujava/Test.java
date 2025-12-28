package com.sindhujava;

 class Test {

	int a=10;
	{
		System.out.print("Inatance block:a="+a);
		a=20;
	}
	public static void main(String[] args) {
		Test t=new Test();
		 
		System.out.println(t.a);
		

	}

}
