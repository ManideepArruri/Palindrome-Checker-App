/* 
 * MAIN CLASS - UseCaseTenPalindromeApp
 * 
 * Case-Insensitive & Space-Ignored Palindrome
 * 
 * This class validates a palindrome after preprocessing the input string to ignore case and spaces. 
 * 
 * @author Developer
 * @version 10.0
 * 
 * */
package com.seveneleven.Palindrome;

import java.util.*;


public class UseCaseTenPalindromeCheckerApp {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Input : ");
		String input = scanner.nextLine();
		System.out.println("Is it a Palindrome? :" + isPalindrome(input));
		scanner.close();
	}
	
	private static boolean isPalindrome(String input) {
		String normalized = input.replace(" ","");
		int n = normalized.length();
		for(int i=0;i<n/2;i++) {
			if(((normalized.charAt(i) != normalized.charAt(n-i-1)) && (Math.abs(normalized.charAt(i)-normalized.charAt(n-i-1)) != 32))) {
				return false;
			}
		}
		return true;
	}

}