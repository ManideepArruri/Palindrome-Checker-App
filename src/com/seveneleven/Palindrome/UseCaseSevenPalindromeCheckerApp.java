/* 
 * MAIN CLASS - UseCaseSevenPalindromeApp
 * 
 * Deque Based Optimized Palindrome Check
 * 
 * This class validates a palindrome using a Deque(Double Ended Queue). 
 * 
 * @author Developer
 * @version 7.0
 * 
 * */
package com.seveneleven.Palindrome;

import java.util.*;


public class UseCaseSevenPalindromeCheckerApp {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Input : ");
		String input = scanner.nextLine();
		System.out.println("Is it a Palindrome? :" + isPalindrome(input));
		scanner.close();
	}
	
	private static boolean isPalindrome(String input) {
		Deque<Character> deque = new ArrayDeque<>();
		for(char ch:input.toCharArray()) {
			deque.offerLast(ch);
		}
		while(deque.size() > 1) {
			if(deque.pollFirst() != deque.pollLast()) {
				return false;
			}
		}
		return true;
	}

}
