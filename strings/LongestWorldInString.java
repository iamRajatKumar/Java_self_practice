public class LongestWorldInString{
    public static void main(String[] args) {

        String str = "Java is a programming language";

        System.out.println(findLongestWord(str));
    }

    public static String findLongestWord(String str) {

        // Step 1: Split the String into words
        String[] words = str.split(" ");

        // Step 2: Create a variable to store the longest word
        int longest = 0;

        StringBuilder sb = new StringBuilder();

        // Step 3: Iterate through the words
        for(int i = 0; i<words.length; i++){
            
            // Step 4: Compare word lengths
            if(words[i].length() > longest){
                longest = words[i].length();
                sb.setLength(0); // Clear the StringBuilder
                sb.append(words[i]);
            }
            
        }
        return sb.toString();
    }
}
