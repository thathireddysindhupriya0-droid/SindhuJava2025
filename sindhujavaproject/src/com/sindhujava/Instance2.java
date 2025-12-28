package com.sindhujava;

public class Instance2 {
	static int a=10;
	int b=20;
	
	
	{
		System.out.println(a);
		System.out.println(b);
	}
	static {
		System.out.println(a);
		
//		System.out.println(b);//Cannot make a static reference to the non-static field b
		//Unresolved compilation problem: 
	}
	void display(){
		System.out.println(a);
		System.out.println(b);
	}
	static void hello(){
		System.out.println(a);
		Instance2 i1 =new Instance2();
		i1.b=30;
		System.out.println(i1.b);
		
		
		
	}

	public static void main(String[] args) {
		Instance2 i1 =new Instance2();
		hello();
		
		i1.display();
		    
		

	}

}






//1]Duplicate method display() in type Instance2
// void display () instance method and then we have to give static display method the display is duplicate  method in class name 
//2]syntax error, insert "VariableDeclarators" to complete LocalVariableDeclaration
//           ----hello; to hello();