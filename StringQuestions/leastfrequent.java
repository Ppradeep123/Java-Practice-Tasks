// Find the least frequent character.
import java.util.*;
class leastfrequent{
	public static void main(String[] args) {
		String a = "adfnifn";
		frequent(a);
	}
	public static void frequent(String a) {
		HashMap < Character, Integer > map = new HashMap < > ();
		int min = Integer.MAX_VALUE;
		for(int i = 0; i < a.length(); i++) {
			char ch = a.charAt(i);
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}
		for(Map.Entry < Character, Integer > entry: map.entrySet()) {
			if(entry.getValue() < min) {
				min = entry.getValue();
			}
		}
		for(Map.Entry < Character, Integer > entry: map.entrySet()) {
			if(entry.getValue() == min) {
				System.out.println(entry.getKey() + " = " + entry.getValue());
			}
		}
	}
}