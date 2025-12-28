package com.sindhujava;
import java.util.Scanner;
public class Dectask2 {
	
	
	 public static void main(String[] args ) {
		
		System.out.println("hello main methid started ");
		
		Scanner s=new Scanner(System.in);
		System.out.println("enter triangle base =");
		
		double base =s.nextDouble();
		System.out.println("enter triangle height =");
		double height =s.nextDouble();
		
		System.out.println("enter circul radius =");
		double radius=s.nextDouble();
		System.out.println("enter  squre side value =");
		int side =s.nextInt();
		System.out.println("enter lenth ==");
		int lenght =s.nextInt();
		System.out.println("enter breadth=");
		int breadth=s.nextInt();
		
		Dectask2 d=new Dectask2();
		//find are of triangular
		double tr=d.findareoftriangle(base,height);
		System.out.println("enter triangular ="+tr);
		//fond ar of circular
		double ci=d. findareofcircle(radius);
		System.out.println("enter radius  ="+ci);
		
		//find are of squre 
		
		double squre =d.findareofsqure(side);
		System.out.println("enter total squre =" +squre);
		//finf area of rectangular
		
		double rect=d.findareofrectaangular(lenght,breadth);
		System.out.println("enter totalrect ="+rect);
	}
  double findareoftriangle(double base,double height) {
	  double tri=0.0;
	  tri =0.5*base*height;
	  return tri;
  }
  double findareofcircle(double radius) {
	  double cir =0.0;
	  cir =Math.PI*radius*radius;
	  return cir;
	  
  }
  double findareofsqure(int side) {
	  double squre=0;
	  squre=side*side;
	  return squre;
	  
  }
  
  double findareofrectaangular(int length,int breadth) {
	  
	  double rect =0;
	  rect=length*breadth;
	  return rect;
  }
}
