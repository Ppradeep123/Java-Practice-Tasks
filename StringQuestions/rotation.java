// Check whether two strings are rotations of each other

class rotation{
	public static void main(String[] args) {
		String a="abcd";
		String b="cab";

		if(a.length()!=b.length()){
			System.out.println("Strings are not rotation to each other");
			return;
		}

		if((a+a).contains(b)){
          System.out.println("Yes");
		}
		else{
			System.out.println("No");
		}
	}
}