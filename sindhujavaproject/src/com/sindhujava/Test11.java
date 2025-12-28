package com.sindhujava;

 class Test11 {
 static int a=10;
 int b;
    public static void main(String[] args) {
    	Test11 e1= new Test11();
    	Test11 e2= new Test11();
    	e1.a=50;
    	e1.b=60;    
    	System.out.println(e2.a+""+e1.b);
    }
 }