package com.practicecode;

public class GreatestCommonDivision {

	public static void main(String[] args) {
		
		int a =24, b =36;
		
		while (b!=a) {
			if(a>b) {
				a=a-b;
			}
			else if (a<b) {
				b=b-a;
			}
		}
		System.out.println("Greatest Common Division" + " : " + a);

	}

}
