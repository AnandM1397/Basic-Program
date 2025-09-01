package com.practicecode;

public class ArmStrongNumber {

	public static void main(String[] args) {
		
		int n =153;
		int temp, Armstrong = 0;
		int Original = n;
		
		while (n>0) {
			temp=n%10;
			temp= (int) Math.pow(temp, 3);
			Armstrong=Armstrong+temp;
			n=n/10;
		}
		if(Armstrong==Original) {
			System.out.println("Armstrong");
		}
		else {
			System.out.println("Not an Armstrong");
		}
		
	}

}
