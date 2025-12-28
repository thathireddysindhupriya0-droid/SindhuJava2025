package com.sindhujava;

 class Example9 {
	// static variable
	    static String companyName = "TCS";
	    
	    // instance variable
	    String employeeName;
        Example9(String name) {
	        employeeName = name;
	    }

	    void display() {
	        System.out.println(employeeName + " works at " + companyName);
	    }

		
		  public static void main(String[] args) {
			  Example9 e1 = new Example9("Sindhu");
			  Example9 e2 = new Example9("Priya");
			       e1.display();
				   e2.display();
			
		// change static variable using class name
		      Example9.companyName = "Infosys";
		           e1.display();
				   e2.display();
					    }
					
			
				}


