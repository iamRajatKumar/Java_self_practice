import java.util.HashMap;
import java.util.Map;

public class DuplicatesWordFrequency {
    public static void main(String[] args) {
        String str = "java is easy java is powerful and easy ";
        findDuplicateWords(str);
    }
    public static void findDuplicateWords(String str){
        String[] words = str.split(" ");
        HashMap<String, Integer> map = new HashMap<>();
        boolean findduplicates = false;
        for(int i=0; i<words.length; i++){
             map.put(words[i], map.getOrDefault(words[i], 0) + 1);
        } 
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if(entry.getValue() >= 2){
                findduplicates = true;
                System.out.println(entry.getKey() + " = " + entry.getValue());
            }         
        }
        if(!findduplicates){
                System.out.println(" No duplicate words ");
        }  
    }
}