package com.practicecode;

public class FindthelastdigitinaNumber {

	public static void main(String[] args) {
		
		int num = 25678;
		int lastdigit = num%10;
		System.out.println("This is the last digit of this number"+" " + lastdigit);
		
		
		// Find the first digit in a number 
		
		int n = 12345;
		while(n>=10) {
			n=n/10;
		}
		 System.out.println("This is the first digit of this number"+" "+ n);

	}

}



