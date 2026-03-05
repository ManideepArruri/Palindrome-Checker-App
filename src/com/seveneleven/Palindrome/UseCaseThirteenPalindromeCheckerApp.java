/* 
 * MAIN CLASS - UseCaseThirteenPalindromeApp
 * 
 * Performance Comparison
 * Strategy Pattern for Palindrome Algorithms (Advanced)
 * 
 * Compare the performance of different palindrome approaches.
 * This class validates a palindrome choosing an algorithm dynamically at runtime.
 * 
 * @author Developer
 * @version 13.0
 * 
 * */

package com.seveneleven.Palindrome;

import java.util.Scanner;

public class UseCaseThirteenPalindromeCheckerApp {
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
                	long start = System.nanoTime();
            		System.out.println("Is it a Palindrome? : " + palindromeChecker.isPalindrome(input));
            		long end = System.nanoTime();
            		System.out.println("Execution Time : " + (end-start) + " ns");
                }

                case 2 -> {
                	System.out.print("Input : ");
                	String input = scanner.nextLine();
                	palindromeChecker.setPalindromeStrategy(new DequeStrategy());
                	long start = System.nanoTime();
            		System.out.println("Is it a Palindrome? : " + palindromeChecker.isPalindrome(input));
            		long end = System.nanoTime();
            		System.out.println("Execution Time : " + (end-start) + " ns");
                }

                case 3 -> System.out.println("Exiting program...");

                default -> System.out.println("Invalid choice");
            }
        }


		scanner.close();
	}
}


