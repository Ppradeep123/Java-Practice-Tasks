// Find the duplicate character.
import java.util.*;
class duplicates {
	public static void main(String[] args) {
		String a = "hsgjsdndsale";

		duplicates(a);

	}

	public static void duplicates(String a){
		LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();

		for(int i=0;i<a.length();i++){
            
            char ch = a.charAt(i);
			map.put(ch,map.getOrDefault(ch,0)+1);

		}

		for(Map.Entry<Character,Integer>entry:map.entrySet()){

			if(entry.getValue()>1){
				System.out.println(entry.getKey());
			    
		}
			}
	}
}