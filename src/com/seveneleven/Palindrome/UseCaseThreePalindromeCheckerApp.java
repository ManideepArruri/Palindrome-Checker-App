/* 
 * MAIN CLASS - UseCaseThreePalindromeApp
 * 
 * Palindrome Check Using String Reverse
 * 
 * This class demonstrates basic palindrome validation using reversing the string
 * 
 * @author Developer
 * @version 3.0
 * 
 * */



package com.seveneleven.Palindrome;

import java.util.Scanner;

public class UseCaseThreePalindromeCheckerApp {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Original : ");
		String original = scanner.nextLine();
		String reversed = reverse(original);
		System.out.println("Reversed : "+ reversed);
		System.out.println("Is it a Palindrome? :" + isPalindrome(original,reversed));
		scanner.close();
	}
	private static String reverse(String original) {
		StringBuilder reverse = new StringBuilder();
		for(int i=original.length()-1;i>=0;i--) {
			reverse.append(original.charAt(i));
		}
		return reverse.toString();
	}
	private static boolean isPalindrome(String input1,String input2) {
		int n = input1.length();
		for(int i=0;i<n;i++) {
			if(input1.charAt(i) != input2.charAt(i)) {
				return false;
			}
		}
		return true;
	}
}
