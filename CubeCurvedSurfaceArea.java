package com.nit.java.d4;
import java.util.Scanner;
public class CubeCurvedSurfaceArea 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter side of the cube: ");
        double side = sc.nextDouble();
        double area = 6 * side * side;
        System.out.println("Curved Surface Area of the cube = " + area);
        sc.close();
	}

}
