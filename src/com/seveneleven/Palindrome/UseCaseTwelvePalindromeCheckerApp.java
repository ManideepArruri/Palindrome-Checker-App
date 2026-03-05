/* 
 * MAIN CLASS - UseCaseTwelvePalindromeApp
 * 
 * Strategy Pattern for Palindrome Algorithms (Advanced)
 * 
 * This class validates a palindrome choosing an algorithm dynamically at runtime.
 * 
 * @author Developer
 * @version 12.0
 * 
 * */

package com.seveneleven.Palindrome;

import java.util.Scanner;

public class UseCaseTwelvePalindromeCheckerApp {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		PalindromeChecker palindromeChecker = new PalindromeChecker();
		
		int choice = 0;

        while (choice != 3) {

            System.out.println("\nMenu");
            System.out.println("1. Palindrome Checker Using Stack");
            System.out.println("2. Palindrome Checker Using Deque");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {

                case 1 -> {
                	System.out.print("Input : ");
                	String input = scanner.nextLine();
                	palindromeChecker.setPalindromeStrategy(new StackStrategy());
            		System.out.println("Is it a Palindrome? :" + palindromeChecker.isPalindrome(input));
                }

                case 2 -> {
                	System.out.print("Input : ");
                	String input = scanner.nextLine();
                	palindromeChecker.setPalindromeStrategy(new DequeStrategy());
            		System.out.println("Is it a Palindrome? :" + palindromeChecker.isPalindrome(input));
                }

                case 3 -> System.out.println("Exiting program...");

                default -> System.out.println("Invalid choice");
            }
        }


		scanner.close();
	}
}


