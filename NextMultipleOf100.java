package com.nit.java.d5;

public class NextMultipleOf100 
{

	public static void main(String[] a)
	{
		if (a.length==0) 
		    {
			System.out.println("");
			return;
			}
	
	  int n = Integer.parseInt(a[0]);
		if (n<=0) 
		{
			System.out.println("-1");
		}
		else 
		{
			int nextMultiple = ((n/100)+1)*100;
			System.out.println("Next Multiple of 100 : "+nextMultiple);
		}

	}

}
