// anagrams
import java.util.*;
class anagrams {
	public static void main(String[] args) {
		String a = "listen";
		String b = "silent";
		if(a.length() != b.length()) {
			System.out.println("Strings are not Anagrams");
			return;
		}
		HashMap < Character, Integer > check1 = new HashMap < > ();
		HashMap < Character, Integer > check2 = new HashMap < > ();
		for(int i = 0; i < a.length(); i++) {
			char ch = a.charAt(i);
			check1.put(ch, check1.getOrDefault(ch, 0) + 1);
		}
		for(int i = 0; i < b.length(); i++) {
			char ch = b.charAt(i);
			check2.put(ch, check2.getOrDefault(ch, 0) + 1);
		}
		if(check1.equals(check2)) {
			System.out.println("string is Anagrams");
		} else {
			System.out.println("Strings are not Anagrams");
		}
	}
}