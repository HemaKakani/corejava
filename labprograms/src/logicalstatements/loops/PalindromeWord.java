package logicalstatements.loops;

import java.util.Scanner;

public class PalindromeWord {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a word:");
		String word=sc.next();
		
		if(findPalindrome(word)) {
			System.out.println("Word is a palindrome");
		}else{
			System.out.println("Word is not a palindrome");
		}

	}
	
	static boolean findPalindrome(String word) {
		int start=0;
		int end=word.length()-1;
		
		boolean isPalindrome=true;
		
		while(start<end) {
			if(word.charAt(start)!=word.charAt(end)) {
				isPalindrome=false;
				break;
			}
			start++;
			end--;
		}
		return isPalindrome;
	}

}
