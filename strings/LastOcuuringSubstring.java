public class LastOcuuringSubstring {
    public static void main(String[] args) {
    // System.out.println(myLastIndexOf("banana", "ana"));
    System.out.println(myLastIndexOf("hello", ""));
    }

    public static int myLastIndexOf(String str, String sub) {

        int slen = str.length();
        int subslen = sub.length();
        for(int i=slen-subslen; i>=0 ; i--){
            int matchCount = 0;
            for(int j=0; j<subslen;j++){
                char c = str.charAt(i+j);
                char subchar = sub.charAt(j);
                if(c == subchar){
                    matchCount++;
                }
                else{
                    break;
                }
            }
            if(matchCount == subslen){
                return i;
            }
        }
        return -1;
    }
}
