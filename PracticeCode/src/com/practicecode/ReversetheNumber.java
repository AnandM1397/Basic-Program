package com.practicecode;

public class ReversetheNumber {

	public static void main(String[] args) {
		int n = 456732;
		int rev = 0;
		while(n!=0) 
		{
			int digit = n%10;
			rev = rev*10+digit;
			n=n/10;
		}
		System.out.println(rev);

	}

}
