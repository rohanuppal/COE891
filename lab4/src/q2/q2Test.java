package q2;

import static org.junit.Assert.*;
import org.junit.Test;

public class q2Test {
	q2 q = new q2();
	
	// T1: s == null -> exception
	@Test (expected = NullPointerException.class)
	public void testPalindromeNull() {
		String s = null;
		q2.isPalindrome(s);
	}
	
	// T2: (loop not executed)
	@Test
	public void testPalindrome1() {
		String s = "sa";
		assertFalse(q2.isPalindrome(s));
	}
	
	// T3: valid palindrome
	@Test
	public void testPalindrome2() {
		String s = "saas";
		assertTrue(q2.isPalindrome(s));
	}
	
	// T4: not a palindrome (mismatch found)
	@Test
	public void testPalindrome3() {
		String s = "saaa";
		assertFalse(q2.isPalindrome(s));
	}
}
