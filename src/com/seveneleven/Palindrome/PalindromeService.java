package com.seveneleven.Palindrome;

public class PalindromeService {
	protected static boolean isPalindrome(String input) {
		int start = 0,end = input.length()-1;
		while(start < end) {
			if(input.charAt(start) != input.charAt(end)) {
				return false;
			}
			start++;
			end--;
		}
		return true;
	}
}
