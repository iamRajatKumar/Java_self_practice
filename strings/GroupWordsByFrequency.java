import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupWordsByFrequency {
    public static void main(String[] args) {
        String str = "java is easy java is powerful python easy";
        groupWordsByFrequency(str);
    }

    public static void groupWordsByFrequency(String str) {
        String[] words = str.split(" ");
        HashMap<String, Integer> freqMap = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            freqMap.put(words[i], freqMap.getOrDefault(words[i], 0) + 1);
        }
        HashMap<Integer, List<String>> groupedWords = new HashMap<>();
        for (Map.Entry<String, Integer> entry : freqMap.entrySet()) {
            String word = entry.getKey();
            Integer freq = entry.getValue();
            if (groupedWords.containsKey(freq)) {
                groupedWords.get(freq);
                groupedWords.get(freq).add(word);
            } else {
                ArrayList<String> list = new ArrayList<>();
                list.add(word);
                groupedWords.put(freq, list);
            }
        }
        for (Map.Entry<Integer, List<String>> entry : groupedWords.entrySet()) {
            System.out.println("Frequency " + entry.getKey() + ": " + entry.getValue());
        }
    }
}
