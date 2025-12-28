package com.sindhujava;
    
public class hello {
	
    int a;              //instance variable         
    String name;
    static int b;      // static variable
    static String idname;
    
    
    

    static{                  // static block
        System.out.print("hello static");
        hello h1=new hello();
        h1.a=10;
        h1.name="sindhu";
        System.out.println(h1.a);
        System.out.println(h1.name);

    }
     static void welcome() { // static method 

        System.out.println("hello static method");
     }
      public static void main(String[] args){
        System.out.println("hello main method");
       
        System.out.println(b);
        System.out.println(idname);
        welcome();
      }

}
