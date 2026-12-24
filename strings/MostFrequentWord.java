import java.util.HashMap;

public class MostFrequentWord {
 public static void main(String[] args) {
    System.out.println(findMostFrequentWord("apple mango apple banana apple mango"));
 }

 public static String findMostFrequentWord(String str) {

    String[] words = str.split(" ");
    int maxCount = 0;
    String mostFrequentWord = null;
    HashMap<String, Integer> map = new HashMap<>();
    for(int i=0; i<words.length;i++){
        map.put(words[i], map.getOrDefault(words[i], 0) + 1);
        if(map.get(words[i]) > maxCount) {
            maxCount = map.get(words[i]);
            mostFrequentWord = words[i];
        }
    }   
    return mostFrequentWord;
}
}
