package com.arrays;

import java.util.Arrays;

public class BubbleSort {
	
	public static void main(String[] args) {
		
		
//		Step 1: Bubble Sort is used to arrange array elements in ascending or descending order.

//		Step 2: Compare two adjacent elements in the array.

//		Step 3: If the first element is greater than the second element, swap them.

//		Step 4: Repeat the process until all elements are compared. After each pass, the largest element moves to the last position.

//		Step 5: Continue until the entire array is sorted.
		
		
		int[] a= {64,25,12,22,11};
		
		int temp=0;
		
		for(int i=0;i<a.length-1;i++) {
			
			for(int j=0;j<a.length-1-i;j++) {//4
				if(a[j]>a[j+1]) {
					temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
				
//				[]
			}
		}
		
		System.out.println(Arrays.toString(a));

	}

}
