import java.util.HashMap;
import java.util.Map;

public class WordFrequencyCount {
    public static void main(String[] args) {

        String str = "Java is easy Java is powerful";

        countWordFrequency(str);
    }

    public static void countWordFrequency(String str) {

        String[] words = str.split(" ");

        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < words.length; i++) {
            
            map.put(words[i], map.getOrDefault(words[i], 0) + 1);
            

        }
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

    }
}
