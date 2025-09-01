package com.practicecode;

public class CountTheNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = 1346892;
		int count =0;
		
		while(n!=0) {
			n=n/10;
			count++;
		}
		System.out.println(count);

	}

}
