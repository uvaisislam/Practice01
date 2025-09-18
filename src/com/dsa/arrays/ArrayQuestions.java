package com.dsa.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class ArrayQuestions {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 6, 3, 80, 9, 45, 12, 54};
		int[] sortedArr = selectionSort(arr);
		for(int i : sortedArr) {
			System.out.println(i);
		}
		
	}
	
	//largest element in array
	public static int largest(int[] arr) {
        // code here
        int max = arr[0];
        for(int i = 1 ; i < arr.length ; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
	
	//rotate array by one in clockwise(right) direction
	public static void rotateRightByOne (int[] arr) {
        // code here
        int n = arr.length;
        int previousElement = arr[0];
        arr[0] = arr[n-1];
        for(int i = 1 ; i < n ; i++){
            int temp = arr[i];
            arr[i] = previousElement;
            previousElement = temp;
        }
    }
	
	//second largest in array
	public static int getSecondLargest(int[] arr) {
        // code here
        int largest = arr[0];
        int secondLargest = -1;
        for(int i = 1 ; i < arr.length ; i++){
            if(arr[i] > largest){
                secondLargest = largest;
                largest = arr[i];
            }
            else if(arr[i] < largest && arr[i] > secondLargest){
                secondLargest = arr[i];
            }
            
        }
        return secondLargest;
    }
	
	
	//check if array is sorted
	public static boolean isSorted(int[] arr) {
        // code here
        int previousElement = arr[0];
        for(int i = 1 ; i < arr.length ; i++){
            if(arr[i] < previousElement){
                return false;
            }
            previousElement = arr[i];
        }
        return true;
    }
	
	
	//selection sort
	public static int[] selectionSort(int[] arr) {
        // code here
        int n = arr.length;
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
	
	
	//remove duplicates from sorted array
	public static ArrayList<Integer> removeDuplicates(int[] arr) {
        
        int i = 0;
        for(int j = 1 ; j < arr.length ; j++){
            if(arr[i] != arr[j]){
                i++;
                arr[i] = arr[j];
            }
        }
        ArrayList<Integer> list = new ArrayList<Integer>();
        for(int k = 0 ; k < i+1 ; k++){
            list.add(arr[k]);
        }
        return list;
    }
	
	//reverse an array
	public static int[] reverseArray(int arr[]) {
        // code here
        int start = 0;
        int end = arr.length - 1;
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return arr;
    }
	
	
	//move all zeroes to end
	public static int[] pushZerosToEnd(int[] arr) {
        // code here
        int j = -1;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == 0){
                j = i;
                break;
            }
        }
        if(j == -1) return arr;
        
        for(int i = j + 1 ; i < arr.length ; i++){
            if(arr[i] != 0){
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                j++;
            }
        }
        
        return arr;
    }
	
	
	//two sum - pair with given sum
	public static boolean twoSum(int arr[], int target) {
        // code here
        HashSet<Integer> set = new HashSet<Integer>();
        for(int i = 0 ; i < arr.length ; i++){
            if(set.contains(target - arr[i])){
               return true;
            } 
            set.add(arr[i]);
        }
        return false;
    }
	
	
	// Function to rotate an array by d elements in counter-clockwise(left) direction.
    static void rotateArr(int arr[], int d) {
        // add your code here
        int n = arr.length;
        d = d%n;
        //reverse first k elements
        reverseArray(0, d-1, arr);
        //reverse last n-d elements
        reverseArray(d, n-1, arr);
        //reverse whole array
        reverseArray(0, n-1, arr);
    }
    
    static void reverseArray(int start, int end, int[] arr){
        while(start <= end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    
    
    
    //Union of two sorted arrays
    public static ArrayList<Integer> findUnion(int a[], int b[]) {
        // code here
        ArrayList<Integer> list = new ArrayList<Integer>();
        int i = 0;
        int j = 0;
        while(i < a.length && j < b.length){
            if(a[i] <= b[j]){
                if(list.size() == 0 || list.get(list.size() - 1) != a[i]){
                    list.add(a[i]);   
                }
                i++;
            } else {
                if(list.size() == 0 || list.get(list.size() - 1) != b[j]){
                    list.add(b[j]);   
                }
                j++;
            } 
        }
        for(int k = i ; k < a.length ; k++){
            if(list.size() == 0 || list.get(list.size() - 1) != a[k]){
                    list.add(a[k]);   
                }
        }
        for(int k = j ; k < b.length ; k++){
            if(list.size() == 0 || list.get(list.size() - 1) != b[k]){
                    list.add(b[k]);   
                }
        }
        return list;
    }
    
    
    //missing in array
    //using sum of n numbers
    static int missingNum(int arr[]) {
        // code here
        int n = arr.length+1;
        long sum = 0;
        for(int i = 0 ; i < n-1 ; i++){
            sum += arr[i];
        }
        //sum of n numbers
        long sumN = (n*(n+1))/2;
        return (int) (sumN - sum);
    }
    
    
    //missing in array
    //using xor operator
    //xor of two same numbers is 0 and xor or a number with 0 is number itself i.e, n^n=0 and n^0=n
    int missingNumUsingXor(int arr[]) {
        // code here
        int n = arr.length;
        int xorOfArr = 0;
        int xorOfN = 0;
        for(int i = 0 ; i < n ; i++){
            xorOfArr = xorOfArr ^ arr[i];
        }
        for(int i = 1 ; i <= n+1 ; i++){
            xorOfN = xorOfN ^ i;
        }
        return xorOfN ^ xorOfArr;
    }
    
    
    //max consecutive bits in binary array consisting of 0's and 1's
    public static int maxConsecutiveBits(int[] arr) {
        // code here
        int count = 0;
      int max = 0;
      int previousElement = arr[0]      ;
      for(int i = 1 ; i < arr.length ; i++){
        if(arr[i] == previousElement){
            count++;
        } else{
            previousElement = arr[i];
            count = 0;
        }
        max = Math.max(max, count);
      }
      return max+1;
    }
    
    
    //find element which appears only once in an array where every element appears twice except one element
    public static int findUnique(int[] arr) {
        // code here
        int xor = 0;
        for(int i = 0 ; i < arr.length ; i++){
            xor = xor ^ arr[i];
        }
        return xor^0;
    }
    
    
    //two sum problem - returns the indices of pair elements
    public static int[] twoSumIndices(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] result = new int[2];
        for(int i = 0 ; i < nums.length ; i++){
            int compliment = target - nums[i];
            if(map.containsKey(compliment)){
                result[0] = i;
                result[1] = map.get(compliment);
                break;
            }
            map.put(nums[i], i);
        }
        return result;
    }
    
    
    
    // sort 0s, 1s and 2s
    public static int[] sort012(int[] arr) {
        // code here
        int c0 = 0, c1 = 0, c2 = 0, idx = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == 0){
                c0++;
            } else if(arr[i] == 1){
                c1++;
            } else{
                c2++;
            }
        }
        for(int i = 0 ; i < c0 ; i++){
            arr[idx++] = 0;
        }
        for(int i = 0 ; i < c1 ; i++){
            arr[idx++] = 1;
        }
        for(int i = 0 ; i < c2 ; i++){
            arr[idx++] = 2;
        }
        return arr;
    }
    
    
    
    //Given an array arr[]. Find the majority element in the array. If no majority element exists, return -1.
    //Note: A majority element in an array is an element that appears strictly more than arr.size()/2 times in the array.
    int majorityElement(int arr[]) {
        // code here
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0 ; i < arr.length ; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue() > arr.length/2){
                return entry.getKey();
            }
        }
        return -1;
    }
    
	// find majority element using Moore's Voting algorithm
	// If the array contains a majority element, its occurrence must be greater than
	// the floor(N/2). Now, we can say that the count of minority elements and
	// majority elements is equal up to a certain point in the array. So when we
	// traverse through the array we try to keep track of the count of elements and
	// the element itself for which we are tracking the count.
	// After traversing the whole array, we will check the element stored in the
	// variable. If the question states that the array must contain a majority
	// element, the stored element will be that one but if the question does not
	// state so, then we need to check if the stored element is the majority element
	// or not. If not, then the array does not contain any majority element.
    public int majorityElementUsingMVAlgo(int arr[]) {
        // code here
        int count = 0;
        int element = 0;
        
        //applying the algorithm
        for(int i = 0 ; i < arr.length ; i++){
            if(count == 0){
                element = arr[i];
                count++;
            } else if(arr[i] == element){
                count++;
            } else{
                count--;
            }
        }
        
        //checking if the element is the majority element
        int count1 = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == element){
                count1++;
            }
        }
        if(count1 > arr.length/2){
            return element;
        }
        return -1;
    }
}
