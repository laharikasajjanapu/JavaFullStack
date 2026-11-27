package com.arrays;

//output : 2 3 -1 1
import java.util.Arrays;

public class NextGreatestElementRotation {

	public static void main(String[] args) {

		int[] arr = { 1, 2,3,0};
		int[] res = new int[arr.length];

		for (int i = 0; i < arr.length; i++) {
			
			res[i]=-1;
			for (int j = 1; j < arr.length; j++) {
				int index = (i + j) % arr.length;
				if (arr[index] > arr[i]) {
					res[i] = arr[index];
					break;
				}
			}


		}

		System.out.println(Arrays.toString(res));

	}

}
