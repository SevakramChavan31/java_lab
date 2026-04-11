package com.nit.java.d4;

import java.util.Scanner;

public class CompoundInterest
{

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter rate of interest: ");
        double rate = sc.nextDouble();

        double amount = principal * Math.pow((1 + rate / 100), 3);

        System.out.println("Compound Interest Amount after 3 years = " + amount);
        sc.close();
	}
}
