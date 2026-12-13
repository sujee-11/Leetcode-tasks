import java.util.*;

class Main {
    public static void main(String[] args) {
        String sentence = "java is easy java is fun";

        String[] words = sentence.split("\\s+");

        HashMap<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        System.out.println(map);
    }
}
