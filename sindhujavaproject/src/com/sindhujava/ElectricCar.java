package com.sindhujava;

class Vehicle {
	String brand;

	Vehicle(String brand) {
		System.out.println("vehicle constructor ");
		this.brand=brand;
	}
}

  class Car extends Vehicle {
	int ModelYear;

	Car(String brand, int ModelYear) {
      
		super("tvs3");
		this.ModelYear=ModelYear;
		System.out.println("Car constructor ");

	}

}

public class ElectricCar extends Car {
	ElectricCar(String brand, int ModelYear) {
		super("tvs2", 2025);
		System.out.println("Electriccar constructor ");

	}

	void Display() {
		System.out.println(brand);
		System.out.println(ModelYear);

	}

	public static void main(String[] args) {
		ElectricCar c=new ElectricCar("tvs1",2025);
		 c.Display();

	}
}
