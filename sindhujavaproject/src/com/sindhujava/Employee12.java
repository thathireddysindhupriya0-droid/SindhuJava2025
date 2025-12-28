package com.sindhujava;

public class Employee12 {
	static int emp_id=  123;
	static String emp_name ="navya";
	 static double emp_salary =10000;
	{
//		double bonus = emp_salary *0.1;
//		emp_salary =emp_salary+bonus;

		emp_salary =emp_salary+(emp_salary*0.10);
//		emp_salary =emp_salary-(emp_salary*0.10);
		System.out.println("salary= "+ emp_salary+"  id= " +emp_id+" name= " + emp_name);
//		emp_salary++;
		
	}
	

	public static void main(String[] args) {
		Employee12 a=new Employee12();
		
		 


	}

}
