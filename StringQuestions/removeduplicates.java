// Remove duplicate characters from a string.
import java.util.*;
class removeduplicates{
	public static void main(String[] args) {
		String a="ahfbwbw";

		 HashSet<Character> result=new HashSet<>();
         StringBuilder finalstring = new StringBuilder();
		 for(int i=0;i<a.length();i++){

		 	char  ch = a.charAt(i);
		 	if(result.add(ch)){
		 		finalstring.append(ch);
		 	}
		 			 }

		 System.out.println(finalstring);
	}
}