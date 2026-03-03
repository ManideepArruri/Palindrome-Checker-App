/* 
 * MAIN CLASS - UseCaseFourPalindromeApp
 * 
 * Character Array-Based Palindrome Check
 * 
 * This class demonstrates basic palindrome validation using Converting a string to a character array and compare characters.
 * 
 * @author Developer
 * @version 4.0
 * 
 * */



package com.seveneleven.Palindrome;

import java.util.Scanner;

public class UseCaseFourPalindromeCheckerApp {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Input : ");
		String input = scanner.nextLine();
		System.out.println("Is it a Palindrome? :" + isPalindrome(input));
		scanner.close();
	}

	private static boolean isPalindrome(String input) {
		char[] chars = input.toCharArray();
		int start = 0, end = input.length()-1;
		while(start < end) {
			if(chars[start] != chars[end]) {
				return false;
			}
			start++;
			end--;
		}
		return true;
	}
	
	

}
