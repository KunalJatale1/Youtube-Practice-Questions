package com.instragramPractice;

public class WaveArray {
// i have [2,4,7,8,10]; we have to make them waveable 
	// [4,2,8,7,10]

	public static void main(String[] args) {
		int arr[] = { 2, 4, 7, 8, 10 };
		int start = 0, temp = 0;
		int second = start + 1;

		for (int i = 0; i < arr.length-1; i += 2) {
			temp = arr[i];
			arr[i] = arr[i + 1];
            arr[i+1]=temp;  
		}
		
		for(int num:arr) {
			System.out.print( +num+" ");
		}
	}
}
