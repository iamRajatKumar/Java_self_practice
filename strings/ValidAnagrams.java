public class ValidAnagrams {
    public static void main(String[] args) {
        System.out.println(isAnagram("abc", "abcd"));
        System.out.println(isAnagram("hello", "world"));
    }

    public static boolean isAnagram(String str1, String str2) {
        //base condition
        if(str1.equals("") && str2.equals("")){
            return true;
        } 
        
        int s1len = str1.length();
        int s2len = str2.length();
        if(s1len != s2len) return false;
        
        String str3 = "";
        for(int i = 0; i<s1len; i++){
            char c = str1.charAt(i);
            for(int j=0; j<s2len; j++){
                char d = str2.charAt(j);
                if(c == d){
                    str3 +=d;
                    break;
                }
            }
        }
        if(str1.equals(str3)) return true;
        return false;
    }
}
