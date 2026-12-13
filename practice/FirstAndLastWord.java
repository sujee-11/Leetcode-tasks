class Main {
    public static void main(String[] args) {
        String sentence = "Java is very easy";

        String[] words = sentence.trim().split("\\s+");

        System.out.println("First: " + words[0]);
        System.out.println("Last: " + words[words.length - 1]);
    }
}
