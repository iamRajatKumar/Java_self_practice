public class SubstringIndex {
    public static void main(String[] args) {
        System.out.println(myIndexOf("programming","gram"));
        System.out.println(myIndexOf("hello", ""));
    }

    public static int myIndexOf(String str, String sub) {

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
                return i;
            }
        }
        return -1;

    }
}
