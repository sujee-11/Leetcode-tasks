class Main {
    public static void main(String[] args) {
        String sentence = "Java is easy to learn";
        String[] words = sentence.split("\\s+");

        String shortest = words[0];

        for (String word : words) {
            if (word.length() < shortest.length()) {
                shortest = word;
            }
        }

        System.out.println(shortest);
    }
}
