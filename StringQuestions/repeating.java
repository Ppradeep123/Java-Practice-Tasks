// Find the first repeating character.
import java.util.*;
class repeating {
	public static void main(String[] args) {
		String a = "hsgjsdndsaleuwgnweibvacvdv";

		repeating(a);

	}

	public static void repeating(String a){
		HashMap<Character,Integer> map = new HashMap<>();

		for(int i=0;i<a.length();i++){
            
            char ch = a.charAt(i);
			map.put(ch,map.getOrDefault(ch,0)+1);

		}

		for(int i=0;i<a.length();i++){

			char ch = a.charAt(i);

			if(map.get(ch)>1){
				System.out.println("first repeating char is "+ ch);
				return;
			}
		}
	}
}