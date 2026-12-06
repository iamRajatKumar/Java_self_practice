public class MinimumOccuringCharacter {
    public static void main(String[] args) {
        System.out.println(minOccurringChar("banana"));
    }

    public static Character minOccurringChar(String str) {

        int len = str.length();
        int min = Integer.MAX_VALUE; 
        Character minChar = null;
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
                    break;
                }
            }
            if (isCharPresent) {
                continue;
            }
            if(count < min) {
                min = count;
                minChar = c;
            }
        }
        return minChar;
    }
}
