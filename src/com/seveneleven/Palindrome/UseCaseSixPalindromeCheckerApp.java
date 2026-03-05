/* 
 * MAIN CLASS - UseCaseSixPalindromeApp
 * 
 * Queue + Stack Based Palindrome Check
 * 
 * This class validates a palindrome using a Stack and Queue 
 * 
 * @author Developer
 * @version 6.0
 * 
 * */
package com.seveneleven.Palindrome;

import java.util.*;


public class UseCaseSixPalindromeCheckerApp {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Input : ");
		String input = scanner.nextLine();
		System.out.println("Is it a Palindrome? :" + isPalindrome(input));
		scanner.close();
	}
	
	private static boolean isPalindrome(String input) {
		Stack<Character> stack = new Stack<>();
		Queue<Character> queue = new LinkedList<>();
		for(char ch:input.toCharArray()) {
			stack.push(ch);
			queue.offer(ch);
		}
		while(!queue.isEmpty()) {
			if(queue.poll() != stack.pop()) {
				return false;
			}
		}
		return true;
	}

}
