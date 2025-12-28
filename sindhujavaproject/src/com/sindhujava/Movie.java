package com.sindhujava;

public class Movie {
	static  int count;
	 Movie(){
		 
		 count++;
	 }
	 

	public static void main(String[] args) {
		
		
		Movie t1 = new Movie();
		Movie t2 = new Movie();
		Movie t3 = new Movie();
		Movie t4=new Movie();
		

		
		System.out.println(count);
		
		

		
		

	}

}




//class MiddleDigit {
//    public static void main(String[] args) {
//        int num = 123;          // 3-digit number
//        int middle = (num / 10) % 10;   // logic to get middle digit
//        System.out.println(middle);     // print middle digit
//    }
//}

