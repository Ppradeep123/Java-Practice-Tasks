
class longestword {
    public static void main(String[] args) {

        String a = "dhsb vfivb vefvbv hfvfv bve";

        String words[] = a.split("\\s+");

        String longest = "";

        for (int i = 0; i < words.length; i++) {

            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }

        System.out.println("Longest word: " + longest);
        System.out.println("Length: " + longest.length());
    }
}
