/* 
 * MAIN CLASS - UseCaseNinePalindromeApp
 * 
 * Recursive Palindrome Checker
 * 
 * This class validates a palindrome using Recursion.
 * 
 * @author Developer
 * @version 9.0
 * 
 * */
package com.seveneleven.Palindrome;

import java.util.*;


public class UseCaseNinePalindromeCheckerApp {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Input : ");
		String input = scanner.nextLine();
		System.out.println("Is it a Palindrome? :" + isPalindrome(input));
		scanner.close();
	}
	
	private static boolean isPalindrome(String input) {
		return check(input,0,input.length()-1);
	}
	
	private static boolean check(String s,int start,int end) {
		if(start >= end) {
			return true;
		}
		if(s.charAt(start) != s.charAt(end)) {
			return false;
		}
		start++;
		end--;
		return check(s,start,end);
	}

}
