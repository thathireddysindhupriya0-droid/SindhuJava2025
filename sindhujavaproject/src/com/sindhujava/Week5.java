package com.sindhujava;

public class Week5 {
	int holidays;
	int workingdays;

	Week5() {
           System.out.println("no arg in week5");
	}

	public static void main(String[] arg) {
	}

	public static class day extends Week5 {

		public static void main(String[] args) {
			System.out.println("main method started");
			day d = new day();
			d.show();
			
		}
		void show() {
			
			System.out.println(holidays);
			System.out.println(workingdays);
		}
	}
}
