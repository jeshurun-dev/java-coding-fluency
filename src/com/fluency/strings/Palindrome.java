package com.fluency.strings;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		
		//Concepts learnt
		/*
		 * Two pointers
		 * start/end indices
		 * Early exit
		 * O(n)
		 */
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the string to be checked: ");
		String str = sc.nextLine();
		
		int left = 0;
		int right  = str.length() - 1;
		
		while(left<right) {
			if(str.charAt(left) != str.charAt(right)) {
				System.out.println(str+" is not a palindrome");
				return;
			}
			else {
				left++;
				right--;
			}
		}
		
		System.out.println(str+" is a palindrome");
		
		sc.close();
	}
}
