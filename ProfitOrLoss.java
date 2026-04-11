package com.java.nit.d3;

public class ProfitOrLoss {

	public static void main(String[] a) 
	{
		int sp = Integer.parseInt(a[0]);
		int cp = Integer.parseInt(a[1]);
		int profit = sp-cp;
		int loss = cp-sp;
		
		double profitpercentage = (double) (profit/cp)*100;
		double losspercentage = (double) (loss/cp)*100;
		System.out.println("Profit : "+profit);
		System.out.println("Loss : "+loss);
		System.out.println("Percentage Of Profit : "+profitpercentage );
		System.out.println("Percentage Of Loss : "+losspercentage);
//		System.out.println("Profit : "+profit);


	}

}
