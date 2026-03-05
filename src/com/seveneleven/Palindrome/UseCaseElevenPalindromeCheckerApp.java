/* 
 * MAIN CLASS - UseCaseElevenPalindromeApp
 * 
 * Object-Oriented Palindrome Service
 * 
 * This class validates a palindrome using Object oriented design.
 * 
 * @author Developer
 * @version 11.0
 * 
 * */
package com.seveneleven.Palindrome;

import java.util.*;


public class UseCaseElevenPalindromeCheckerApp {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Input : ");
		String input = scanner.nextLine();
		System.out.println("Is it a Palindrome? :" + PalindromeService.isPalindrome(input));
		scanner.close();
	}
}