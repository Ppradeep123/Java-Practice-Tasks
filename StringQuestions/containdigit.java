// Check whether a string contains only digits

class containdigit{
	public static void main(String[] args) {
		String a = "1245676587";
        
        boolean check=true;
        for(int i=0;i<a.length();i++){
              
              char ch = a.charAt(i);
        	if(ch<'0' || ch > '9'){
        		check = false;
        		break;
        	}
        }

         if (check && !a.isEmpty()) {
            System.out.println("String contains only digits");
        } else {
            System.out.println("String does not contain only digits");
        }
	}
}