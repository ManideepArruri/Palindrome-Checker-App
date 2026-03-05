package com.seveneleven.Palindrome;

public class PalindromeChecker {
	private PalindromeStrategy strategy;
	
	public void setPalindromeStrategy(PalindromeStrategy strategy) {
		this.strategy = strategy;
	}
	
	public boolean isPalindrome(String input) {
		return strategy.isPalindrome(input);
	}
}
