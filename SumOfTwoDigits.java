package com.nit.java.d5;

public class SumOfTwoDigits 
{

	public static void main(String[] a) 
	{
		int n = Integer.parseInt(a[0]);
		if(n>=10 && n<=99) 
		{
		 int last=n%10;
		 int first =n/10;
		 int sum = last +first;
		 System.out.println("The Sum Of Two Didit Is :"+sum);
		}
		else if(n<0) 
		{
			System.out.println("The given value is negative"+n);
		}
		else if(n>99) 
		{
			System.out.println("-2");
		}
		else if(n>0 && n<9) 
		{
			System.out.println("-1"); 
		}
   }

}
