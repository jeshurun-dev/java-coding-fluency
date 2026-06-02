package com.fluency.strings;

public class OccuranceCount {

	public static void main(String[] args) {
		
		//concepts practiced
				/*String Traversal
				 * charAt()
				 * Counting pattern
				 * O(n)
				 */
		String str = "programming";
		char target = 'm';
		
		int count = 0;
		
		for(int i = 0; i < str.length(); i++) {
			if(str.charAt(i) == target) {
				count++;
			}
		}
		
		System.out.println("Occurances of m = "+count);
		
	}
}
