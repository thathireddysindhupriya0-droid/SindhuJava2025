package com.sindhujava;

public class Employ123 {
                   
	public static void main(String[] args) {
		double basicsalary=10000;
		double bonus=2000;
		double deduction=1000;
		int totalWorkingDays=31;
		int daysWorked=30;
		double grosssalary =basicsalary +bonus;
		double netsalary=grosssalary-deduction;
		double perDaySalary=basicsalary/totalWorkingDays;
		
		 double earnedSalary = perDaySalary * daysWorked;
		 double remainingDays = totalWorkingDays % daysWorked;
		 System.out.println("grosssalary  "+grosssalary);
		 System.out.println( "netsalary "+netsalary);
		 System.out.println("perDaySalary "+perDaySalary);
		 System.out.println("earnedSalary "+earnedSalary);
		 System.out.println("remainingDays "+remainingDays );
	}

}
