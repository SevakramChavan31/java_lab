package com.nit.basics;

public class SimpleInterest 
{
       public static void main(String[] args) 
    {
    	   float principal = 24000;  
           float rate = 6;           
           float time = 3; 
           
           //calculation of the simple imterest 
           float si = (principal*rate*time)/100;
           float amount = principal + si;
           
           System.out.println("Simple Interest is : "+si);
           System.out.println("Total Amount Is : "+amount);
	}

}



//SI = (P × R × T) / 100

//Amount = P + SI