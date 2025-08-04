package com.test;

public class Test {
	
	public static void main(String[] args) {
		Test t = new Test();
		System.out.println(t.findPalindrome("abac"));
	}
	
	public String findPalindrome(String word) {
		
		String reverse = search(word, word.length());
		
		
		
		return reverse;
		
	}
	int num = 0;
	public String search(String word, int size) {
		String reverse = "";
		word = word.substring(num ++);
		for(int i=word.length()-1; i>= 0 ; i--) {
				reverse += String.valueOf(word.charAt(i));
			
		}
		System.out.println(reverse);
		System.out.println(word);
		if(word.equals(reverse)) {
			return reverse;
		} else {
			search(word, word.length()-num);
		}
		
		return null;
		
	}

}
