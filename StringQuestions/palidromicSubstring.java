class palidromicSubstring {
	public static void main(String[] args) {
		String a = "babad";
		int start = 0;
		int max = 0;
		for(int i = 0; i < a.length(); i++) {
			// odd length palidrome
			int left = i;
			int right = i;
			while(left >= 0 && right < a.length() && a.charAt(left) == a.charAt(right)) {
				if(right - left + 1 > max) {
					max = right - left + 1;
					start = left;
				}
				left--;
				right++;
			}
			left = i;
			right = i + 1;
			while(left >= 0 && right < a.length() && a.charAt(left) == a.charAt(right)) {
				if(right - left + 1 > max) {
					max = right - left + 1;
					start = left;
				}
				left--;
				right++;
			}
		}

		String result = a.substring(start,start+max);
		System.out.println(result);
		System.out.println(max);
	}
}