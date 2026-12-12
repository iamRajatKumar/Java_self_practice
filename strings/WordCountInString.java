public class WordCountInString {
    public static void main(String[] args) {
        System.out.println(countWords("Java    Spring   Boot"));
    }

    public static int countWords(String str) {

        if (str == null || str.isEmpty()) {
            return 0;
        }
        int count = 0;
        boolean isWord = false;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == ' ') {
                isWord = false;
            }
            else if(!isWord){
                count++;
                isWord= true;
            }
            
        }
        return count;
    }
}
