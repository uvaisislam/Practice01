package com.dsa.strings;

public class StringQuestions {

	public static void main(String[] args) {
		//System.out.println(reverseVowels("practice"));
	}
	
	//reverse the vowels in a string
	public static String reverseVowels(String s) {
        // your code here
        char[] charArray = s.toCharArray();
        int start = 0;
        int end = charArray.length - 1;
        while(start < end){
            while(start < end && !isVowel(charArray[start])){
                start++;
            }
            while(start < end && !isVowel(charArray[end])){
                end--;
            }
            if(start < end){
                char temp = charArray[start];
                charArray[start] = charArray[end];
                charArray[end] = temp;
                start++;
                end--;
            }
        }
        return String.valueOf(charArray);
    }
    
    public static boolean isVowel(char a){
        if(a == 'a' || a == 'e' || a == 'i' || a == 'o' || a == 'u' || 
        a == 'A' || a == 'E' || a == 'I' || a == 'O' || a == 'U'){
            return true;
        }
        return false;
    }
}
