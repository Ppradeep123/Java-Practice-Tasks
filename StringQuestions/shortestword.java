// Find the shortest word in a sentence.

class shortestword {
    public static void main(String[] args) {

        String a = "dhsb vfivb vefvbv hfvfv bve";

        String words[] = a.split("\\s+");

        String shortestword = words[0];

        for (int i = 0; i < words.length; i++) {

            if (words[i].length() < shortestword.length()) {
                shortestword = words[i];
            }
        }

        System.out.println("Longest word: " + shortestword);
        System.out.println("Length: " + shortestword.length());
    }
}
