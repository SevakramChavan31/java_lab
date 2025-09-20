package com.nit.basics;

public class DaysInYears {

	public static void main(String[] s) 
	{
		int totalDays=Integer.parseInt(s [0]);
		
		int years = totalDays / 365;
        int remainingDays = totalDays % 365;
        int months = remainingDays / 30;
        int days = remainingDays % 30;
        
        System.out.println("Total Years : "+years);
        System.out.println("Total Months : "+months);
        System.out.println("Total Days : "+days );
	}

}
