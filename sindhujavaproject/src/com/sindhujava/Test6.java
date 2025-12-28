package com.sindhujava;

class Test6 {
 static void staicMethod() {
	 System.out.println("Static Method");
	 
	  
	// instanceMethod();
 }
 void instanceMethod() {
	 System.out.print("Instance Method");
	 instanceMethod();
 }
  public static void main (String[] args) {
	  Test6 obj = new Test6();
	  obj.instanceMethod();
  
	 
		
	}

}
