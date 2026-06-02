package com.fluency.strings;

import java.util.HashSet;
import java.util.Scanner;

public class DistinctChars {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the string: ");
		String str = sc.nextLine();
		
		HashSet<Character> set = new HashSet<>();
		for(int i = 0; i < str.length(); i++) {
			set.add(str.charAt(i));
		}
		
		System.out.println("Distinct chracters = "+set.size());
		
		sc.close();
	}
}
