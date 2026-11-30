// Find all occurrences of a particular 

// occerance.java
import java.util.*;
class occerance{
	public static void main(String[] args) {
		String a = "patilpprbgubb";
        Scanner sc = new Scanner (System.in);
        System.out.println("enter the target");
        char target=sc.next().charAt(0);
        int count=0;
        for(int i=0;i<a.length();i++){
        	if(target==a.charAt(i)){
        		count++;
        	}
        }

        System.out.println(target+" " + "occuerance is "+ count);

	}
}