public class FirstRepeatingCharacter {

    public static void main(String[] args) {
        System.out.println(firstRepeatingChar("banana"));
    }

    public static Character firstRepeatingChar(String str) {
        int len = str.length();
        for (int i = 0; i < len; i++) {
            char c = str.charAt(i);
            int count = 0;
            for (int j = 0; j < len; j++) {
                if (c == str.charAt(j)) {
                    count++;
                }
                if (count == 2) {
                    return c;
                }
                
            }
            // if(count > 1) return c;

        }
        return null;
    }
}
