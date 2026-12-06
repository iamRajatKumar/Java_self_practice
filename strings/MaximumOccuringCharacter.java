public class MaximumOccuringCharacter {
    public static void main(String[] args) {
        System.out.println(maxOccurringChar("aabbcc"));
    }

    public static Character maxOccurringChar(String str) {

        int len = str.length();
        int max = 0; 
        Character maxChar = null;
        for (int i = 0; i < len; i++) {
            int count = 0;
            
            char c = str.charAt(i);
            
            for (int j = 0; j < len; j++) {
                if (c == str.charAt(j)) {
                    count++;
                }
            }

            boolean isCharPresent = false;
            for (int k = 0; k < i; k++) {
                if (c == str.charAt(k)) {
                    isCharPresent = true;
                }
            }
            if (isCharPresent) {
                continue;
            }
            if(count > max) {
                max = count;
                maxChar = c;
            }
        }
        return maxChar;
    }
}
