package com.practicecode;

public class SquareRoot {

    public static void main(String[] args) {
        
        int n = 81;
        int result = 1;
        
        for (int i = 1; i <= n; i++) {
            if (i * i == n) {
                result = i;
                break;
            }
        }
        
        System.out.println("Square root of " + n + " is: " + result);
    }
}
