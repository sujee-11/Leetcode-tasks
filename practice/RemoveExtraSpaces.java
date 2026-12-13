class Main {
    public static void main(String[] args) {
        String sentence = "Java   is   very   easy";

        String result = sentence.trim().replaceAll("\\s+", " ");

        System.out.println(result);
    }
}
