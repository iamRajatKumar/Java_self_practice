import java.util.HashMap;

public class FirstNonRepeatingWord {
    public static void main(String[] args) {
        String str = "java is easy java is powerful";
        findFirstNonRepeatingWord(str);
    }

    public static void findFirstNonRepeatingWord(String str) {
        String[] words = str.split(" ");
        HashMap<String, Integer> map = new HashMap<>();
        boolean repeating = false;
        // Count the frequency of each word
        for (int i = 0; i < words.length; i++) {
            map.put(words[i], map.getOrDefault(words[i], 0) + 1);
        }
        // printing first non repeating word
        for (int i = 0; i < words.length; i++) {
            if (map.get(words[i]) == 1) {
                System.out.println("First non repeating Word is: " + words[i]);
                repeating = true;
                break;
            }
        }
        if (!repeating) {
            System.out.println("No Non repeating words!");
        }

    }
}
