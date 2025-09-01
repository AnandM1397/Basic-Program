package com.practicecode;

public class PrimeorNot {

	public static void main(String[] args) {
		
		 int n = 75;
	        boolean prime = true;
	        
	        for (int i = 2; i < n; i++)  
	        {
	            if (n % i == 0) {       
	                prime = false;
	                break;       
	            }
	        }
	        
	        if (prime) {
	            System.out.println("Prime Number is : " + n);
	        } else {
	            System.out.println("Not a Prime Number : " + n);
	        }

	}

}
