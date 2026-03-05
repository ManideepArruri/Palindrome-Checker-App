/* 
 * MAIN CLASS - UseCaseFivePalindromeApp
 * 
 * Stack Based Palindrome Check
 * 
 * This class validates a palindrome using a Stack data structure which follows the LIFO principle.
 * 
 * @author Developer
 * @version 5.0
 * 
 * */
package com.seveneleven.Palindrome;

import java.util.*;


public class UseCaseFivePalindromeCheckerApp {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Input : ");
		String input = scanner.nextLine();
		System.out.println("Is it a Palindrome? :" + isPalindrome(input));
		scanner.close();
	}
	
	private static boolean isPalindrome(String input) {
		Stack<Character> stack = new Stack<>();
		for(char ch:input.toCharArray()) {
			stack.push(ch);
		}
		for(char ch:input.toCharArray()) {
			if(ch != stack.pop()) {
				return false;
			}
		}
		return true;
	}

}
