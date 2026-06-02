package com.fluency.strings;

public class FirstOccurance {

	public static void main(String[] args) {
		
		//concepts practiced
		/* String Traversal
		 * Early exit
		 * Search pattern
		 * O(n)
		 */
		String str = "programming";
		char target = 'g';
		
		int index = 0;
		
		for(int i = 0; i < str.length(); i++) {
			if(str.charAt(i) == target) {
				index = i;
				System.out.println("First occurance of g = "+index);
				return;
			}
		}
		System.out.println("Character not found");
	}
}
