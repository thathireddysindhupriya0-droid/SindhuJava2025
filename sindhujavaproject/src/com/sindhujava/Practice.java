package com.sindhujava;

public class Practice {
	static int count;
static void hello() {
	System.out.println(count++);
//	count++;
}

public static void main(String[] args) {
	Practice p=new Practice();
	Practice p1=new Practice();
	hello();
}
}
