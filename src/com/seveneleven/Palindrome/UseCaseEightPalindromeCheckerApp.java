/* 
 * MAIN CLASS - UseCaseEightPalindromeApp
 * 
 * Linked List-Based Palindrome Checker
 * 
 * This class validates a palindrome using a LinkedList.
 * 
 * @author Developer
 * @version 8.0
 * 
 * */
package com.seveneleven.Palindrome;

import java.util.*;

class Node {
    char data;
    Node next;

    Node(char data) {
        this.data = data;
        this.next = null;
    }
}
public class UseCaseEightPalindromeCheckerApp {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Input : ");
		String input = scanner.nextLine();
		Node head = null;
		Node temp = null;
		for(char ch:input.toCharArray()) {
			Node newNode = new Node(ch);
			if(head == null) {
				head = newNode;
				temp = head;
			}
			else {
				temp.next = newNode;
				temp = newNode;
			}
		}
		System.out.println("Is it a Palindrome? :" + isPalindrome(head));
		scanner.close();
	}
	
	private static boolean isPalindrome(Node head) {
		if(head == null || head.next == null) {
			return true;
		}
		Node slow = head;
		Node fast = head;
		while(fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}
		Node prev = null;
		Node curr = slow;
		while(curr != null) {
			Node next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
		}
		Node first = head;
		Node second = prev;
		while(second != null) {
			if(first.data != second.data) {
				return false;
			}
			first = first.next;
			second = second.next;
		}
		return true;
	}

}