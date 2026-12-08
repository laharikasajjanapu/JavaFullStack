package com.arrays;

import java.util.Scanner;

public class KthLargestWithoutSorting {

	public static void main(String[] args) {
		
		int[] a= {4,7,5,4,3};
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter K value");
		int k=sc.nextInt();
		if(k>a.length || k<=0) {
			System.out.println("Invalid");
			return;
		}
		
		int max=Integer.MIN_VALUE;
		int currentMax=0;
		
		for(int i=1;i<k;i++) {
			
			currentMax=Integer.MIN_VALUE;
			for(int j=0;j<a.length;j++) {
				if(a[j]>currentMax && a[j]<max) {
					currentMax=a[j];
				}
			}
			max=currentMax;
		}
		sc.close();

	}

}
