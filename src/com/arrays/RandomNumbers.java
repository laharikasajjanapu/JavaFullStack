package com.arrays;

import java.util.Random;
import java.util.Scanner;

public class RandomNumbers {
    public static void main(String[] args) {

        Random r = new Random();

        int num = r.nextInt(100);
        
        Scanner sc=new Scanner(System.in);
        int attempts=0;
        int n;
        while(attempts<3) {
        	
        	System.out.println("Guess Number");
        	n=sc.nextInt();
        	if(n>num) {
        		System.out.println("Too high");
        	}
        	else if(n<num) {
        		System.out.println("Too low");
        	}
        	else {
        		System.out.println("Your Guess is right");
        	}
        
        attempts++;
        
    }
        System.out.println("Random Number: " + num);
        
        sc.close();
    }
}