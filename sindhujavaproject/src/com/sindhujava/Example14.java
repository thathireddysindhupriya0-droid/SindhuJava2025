package com.sindhujava;

public class Example14 {
	static int accno= 1234;               //static int accno=1234;  
	static  int count;
     int no;
     int balance;
     String name;
     Example14 (String n,int b){
    	 no =accno;
  	 accno/=10;                   //     accno=accno *10 +(accno%10+1);               //  	 accno/=10;         
    	 name=n;
    	 balance=b;
    	 count++;
     }
     void show() {
    	 System.out.println(no+""+name+""+balance);
     }
	public static void main(String[] args) {
    new Example14 ("sindhu",10000).show();
    new Example14 ("bhavana",20000).show();
    new Example14 ("pavitra",30000).show();
    new Example14 ("sravya",40000).show();
    System.out.println("total accounts :"+count);
    
    

	}

}




//no =accno++;   *******1234,1235,1236,1237
//1234sindhu10000
//1235bhavana20000
//1236pavitra30000
//1237sravya40000
//total accounts :4


//no =accno--;  ****1234 ,1233,1232,1231
//1234sindhu10000
//1233bhavana20000
//1232pavitra30000
//1231sravya40000
//total accounts :4



//static int accno= 1; (constractor change)
//no =accno;
//accno=accno *10 +(accno%10+1); 
//1sindhu10000
//12bhavana20000
//123pavitra30000
//1234sravya40000
//total accounts :4

