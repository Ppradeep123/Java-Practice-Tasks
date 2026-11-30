// Count the number of words in a sentence
import java.util.*;
class countwords{
	public static void main(String[] args) {
		String a= "gru wrhff wfbhw fwbf  ";
          
        String words[]=a.trim().split(" ");
        int count = words.length;
        System.out.println("no of words in sentence = " + count);

	}
}