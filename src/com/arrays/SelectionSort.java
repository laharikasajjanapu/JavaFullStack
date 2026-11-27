package com.arrays;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {

//		Step 1 : Find Smallest Element in the Array
		
//		Step 2 : Swapping it with first element
		
//		Step 3 : Finding the next smallest element
		
//		Step 4 : Repeating the process until the array is sorted
		
		int a[]= {9,8,7,6,5};
		
		int temp=0;
		
		for(int i=0;i<a.length-1;i++) {
			int minIndex=i;
			for(int j=i+1;j<a.length;j++) {//4
				if(a[j]<a[minIndex]) { //1->8<9  2->7<8  3->6<7  5->5<6
					minIndex=j;//minindex=1 -->2 -->3 -->4
					
//					{
				}
			}
			temp=a[minIndex];
			a[minIndex]=a[i];
			a[i]=temp;
		}
		
		System.out.println(Arrays.toString(a));

	}

}
