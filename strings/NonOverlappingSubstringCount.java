public class NonOverlappingSubstringCount {
    public static void main(String[] args) {
        
        System.out.println(countNonOverlappingOccurrences("aaaaaa","aaa"));
        System.out.println(countNonOverlappingOccurrences("aaaaaaaaaa", "aaab"));
               
    }

    public static int countNonOverlappingOccurrences(String str, String sub) {
        if(str == null || sub == null || str.isEmpty() || sub.isEmpty()) return 0;
        int slen = str.length();
        int subslen = sub.length();
        int count=0;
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
                count++;
                i+= subslen-1;
            }
        }
        return count;
    }
}
