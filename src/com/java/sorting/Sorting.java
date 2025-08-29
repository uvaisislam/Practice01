package com.java.sorting;

public class Sorting {
	public static void main(String[] args) {
		int[] arr = {4, 1, 3, 9, 7};
		int[] sortedArray = selectionSort(arr, arr.length);
		for(int i = 0 ; i < arr.length ; i++) {
			System.out.println(sortedArray[i]);
		}
	}
	
	public static int[] selectionSort(int arr[], int n) {
		for(int i = 0 ; i < n ; i++) {
			int mini = i;
			for(int j = i + 1 ; j < n ; j++) {
				if(arr[j] < arr[mini]) {
					mini = j;
				}
			}
			int temp = arr[i];
			arr[i] = arr[mini];
			arr[mini] = temp;
		}
		return arr;
	}

}
