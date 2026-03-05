package com.seveneleven.Palindrome;
import java.util.*;
public class DequeStrategy implements PalindromeStrategy{

	@Override
	public boolean isPalindrome(String input) {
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
