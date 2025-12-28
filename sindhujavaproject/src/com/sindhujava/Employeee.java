package com.sindhujava;

public class Employeee {
	int empid;
	String name;
	double salary;
	String Companyname = "Tech World";

	Employeee(int empid, String name, double salary) {
		this.empid = empid;
		this.name = name;
		this.salary = salary;

	}

	Employeee(Employeee e1) {
		this.empid = e1.empid;
		this.name = e1.name;
		salary = 200000;

	}

	void show() {
		System.out.println(empid);
		System.out.println(name);
		System.out.println(salary);

		System.out.println(Companyname);
	}

	public static void main(String[] args) {
		Employeee e1 = new Employeee(1234, "sindhu", 10000);
		e1.show();
		Employeee e2 = new Employeee(e1);
		e2.show();

	}

}
