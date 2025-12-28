package com.sindhujava;

public class Gc {

		@Override
			protected void finalize() throws Throwable {
				System.out.println("finalize called !");
			}
			public static void main(String[] args) {
				System.out.println("main method started !");
				Gc c1 = new Gc ();// --> memory
//				com.javaintro.Customer@1dbd16a6 --> 1
				Gc  c2 = new Gc ();// --> memory
//				com.javaintro.Customer@7ad041f3  --> 1
				Gc c3 = new Gc ();// --> memory
//				com.javaintro.Customer@251a69d7  --> 2
				// nullifying the object reference
				c1 = null;
				Gc  c4 = new Gc ();
				// Re-assigining the object
				c2 = c4;
				// Anonymous object
				new Gc ();
				System.gc();// --> Runs the garbage collector in the Java Virtual Machine.
				System.out.println(c1);// -->1
				System.out.println(c2);// -->2
				System.out.println(c3);// -->3
				System.out.println(c4);// -->3
			}
		
}
