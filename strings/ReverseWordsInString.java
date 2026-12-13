public class ReverseWordsInString {
    public static void main(String[] args) {
        System.out.println(reverseWords("Hello World"));
    }

    public static String reverseWords(String str) {

        // Step 1: Split the String into individual words
        String[] words = str.split(" ");

        // Step 2: Create StringBuilder
        StringBuilder sb = new StringBuilder();

        // Step 3: Traverse the words array backwards
        for (int i = words.length - 1; i >= 0; i--) {

            // Step 4: Append the current word
            if(!words[i].isEmpty()){
                sb.append(words[i]);
            }
            
            // Step 5: Handle spaces between words
            if(i!=0){
                sb.append(" ");
            }
            
        }

        // Step 6: Return the reversed words
        return sb.toString();
    }
}


