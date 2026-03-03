/* 
 * MAIN CLASS - UseCaseTwoPalindromeApp
 * 
 * Hardcoded Palindrome Validation
 * 
 * This class demonstrates basic palindrome validation using hardcoded string
 * 
 * @author Developer
 * @version 2.0
 * 
 * */


package com.seveneleven.Palindrome;

import java.util.Scanner;

public class UseCaseTwoPalindromeCheckerApp {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Input text : ");
		String input = scanner.nextLine();
		System.out.println("Is it a Palindrome? :" + isPalindrome(input));
		scanner.close();
	}
	
	private static boolean isPalindrome(String input) {
		int n = input.length();
		for(int i=0;i<n/2;i++) {
			if(input.charAt(i) != input.charAt(n-i-1)) {
				return false;
			}
		}
		return true;
	}
}
