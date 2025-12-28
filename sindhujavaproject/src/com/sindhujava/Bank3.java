package com.sindhujava;

public class Bank3 {
            
		    String username;
			int bal=5000;
			static int accnum=1234;
			
			{
				accnum++;
			}
			void display(){
				System.out.println(username + " " + bal +" " + accnum);
				
				}
			void display1() {
				System.out.println(username + " " + bal +" " + accnum);
			}
			
			public static void main(String[] args) {
				Bank3 L=new Bank3();
				L.display();
				Bank3 L1=new Bank3();
				L1.display1();
					

			}

		}

	
