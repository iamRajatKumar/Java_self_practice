public class ValidAnagrams {
    public static void main(String[] args) {
        // System.out.println(isAnagram("listen", "silent"));
        System.out.println(isAnagram("aaa", "aaa"));
    }

    public static boolean isAnagram(String str1, String str2) {
        
        // base conditions
        int s1len = str1.length();
        int s2len = str2.length();
        if (s1len != s2len)
            return false;

        for (int i = 0; i < str1.length(); i++) {

            char c = str1.charAt(i);

            int count1 = 0;
            int count2 = 0;

            boolean isDuplicate = false;
            // Check for duplicates in str1
            for (int j = 0; j < i; j++) {
                if (str1.charAt(j) == c) {
                    isDuplicate = true;
                    break;
                }
            }
            if(isDuplicate) {
                continue; // Skip counting for duplicate characters
            }

            // Count occurrences in str1
            for (int j = 0; j < s1len; j++) {
                if (c == str1.charAt(j)) {
                    count1++;
                }
            }

            // Count occurrences in str2
            for (int k = 0; k < s2len; k++) {
                if (c == str2.charAt(k)) {
                    count2++;
                }
            }

            // Compare both counts
            if (count1 != count2) {
                return false;
            }
        }

        return true;
    }
}

// String str3 = "";
// for(int i = 0; i<s1len; i++){
// char c = str1.charAt(i);
// for(int j=0; j<s2len; j++){
// char d = str2.charAt(j);
// if(c == d){
// str3 +=d;
// break;
// }
// }
// }
// if(str1.equals(str3)) return true;
// return false;
// }
// }
