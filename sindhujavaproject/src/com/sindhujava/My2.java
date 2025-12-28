package com.sindhujava;

public class My2 {
	
//	    static int a = 10;
//	    int b = 20;
//	    {
//	        a++;
//	        b++;
//	    }
//	     {
//	        a++;
//	        b++;
//	    }
//	    public static void main(String[] args) {
//	        My2 obj1 = new My2 ();
//	        My2  obj2 = new My2 ();
//	        System.out.println(obj1.a + " " + obj1.b);
//	    }
//	}
	
	
//	
//	    static int totalStudents = 0; // shared
//	    int rollNo;                   // unique
//
//	{
//        rollNo = rollNo;
//	        totalStudents++;
//	    }
//
//	    void show() {
//	        System.out.println("RollNo: " + rollNo + " | Total: " + totalStudents);
//	    }
//
//	    public static void main(String[] args) {
//	        My2 s1 = new My2();
//	        My2 s2 = new My2();
//	        My2 s3 = new My2();
//              s1.rollNo=1;
//              s2.rollNo=2;
//              s3.rollNo=3;
//	        s1.show();
//	        s2.show();
//	        s3.show();
//	    }
//	}
//
//
//
//	
	static int totalStudents = 0;
	int rollNo; 
	  {
		 rollNo++;
		 totalStudents++;
	 }
	 void display() {
		 System.out.println("total:"+totalStudents+ "rollno:"+rollNo);
	 }
	 public static void main (String[] args) {
		 My2 m1=new My2();
		 My2 m2=new My2();
//		 m1.rollNo=1;
		 m1.display();
		 m2.display();
		 
	 }
}
		