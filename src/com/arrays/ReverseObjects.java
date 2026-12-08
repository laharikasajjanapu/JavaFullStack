package com.arrays;

import java.util.Arrays;

public class ReverseObjects {

	public static void main(String[] args) {
		
		Object arr[]= {10,new Object[] {70,60,50},20,new Object[] {10,20,30},70};
		
		int start=0;
		int end=arr.length-1;
		Object temp=0;
		
		while(start<end) {
			temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i] instanceof Object[]) {
				Object[] arr2=(Object[]) arr[i];
				start=0;
				end=arr2.length-1;
				while(start<end) {
					temp=arr2[start];
					arr2[start]=arr2[end];
					arr2[end]=temp;
					start++;
					end--;
				}
			}
		}
		
		
		System.out.println(Arrays.deepToString(arr));
		
		

	}

}
