public class StringContainsMethod {
    public static void main(String[] args) {
        // System.out.println(myContains("programming", "java")); // true
        // System.out.println(myContains("Hello World", "World")); // false
        System.out.println(myContains("programming", "pro"));
        System.out.println(myContains("Hello", ""));
        System.out.println(myContains("banana", "ana"));
    }

    public static boolean myContains(String str, String sub) {

        int slen = str.length();
        int subslen = sub.length();
        for(int i=0; i<= slen-subslen; i++){
            int matchCount = 0;
            for(int j=0; j<subslen;j++){
                char c = str.charAt(i+j);
                char subchar = sub.charAt(j);
                if(c == subchar){
                    matchCount++;
                }else{
                     break;
                }
            }
            if(matchCount == subslen){
                return true;
            }
        }
        return false;

    }
}
