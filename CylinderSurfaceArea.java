package com.nit.java.d4;

import java.util.Scanner;

public class CylinderSurfaceArea {

	public static void main(String[] args) {
		final double PI = 3.14;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of the cylinder: ");
        double r = sc.nextDouble();

        System.out.print("Enter height of the cylinder: ");
        double h = sc.nextDouble();

        double area = 2 * PI * r * r + 2 * PI * r * h;
        System.out.println("Total Surface Area of the Cylinder = " + area);
        sc.close();

        

	}

}
