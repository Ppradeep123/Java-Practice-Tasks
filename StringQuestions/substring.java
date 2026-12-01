import java.util.*;
class substring{
	public static void main(String[] args) {
		String a="abcdabchilfhdk";
        
        HashSet<Character> set = new HashSet<>();

        int left=0;
        int max=0;
        int start=0;

        for(int right=0;right<a.length();right++){
        	char ch = a.charAt(right);

        	while(set.contains(ch)){
        		set.remove(a.charAt(left));
        			left++;
        		
        	}

        	set.add(ch);

        	if(right-left+1>max){
        		max=right-left+1;
        		start=left;
        	}
        }

        String result = a.substring(start,start+max);
         System.out.println("Longest substring: " + result);
        System.out.println("Length: " + max);


	}
}