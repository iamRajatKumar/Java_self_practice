public class OverlappingSubstringCount {
    public static void main(String[] args) {
        System.out.println(countSubstringOccurrences("aaaaaaaaaa", "aaaa"));
    }

    public static int countSubstringOccurrences(String str, String sub) {
        //base condition
        if(str == null || sub == null || str.isEmpty() || sub.isEmpty()) return 0;
        int slen = str.length();
        int subslen = sub.length();
        int count = 0;
        for(int i=0; i<=slen-subslen; i++){
            int matchCount = 0;
            for(int j = 0; j<subslen; j++){
                char c = str.charAt(i+j);
                char s = sub.charAt(j);
                if(c == s){
                    matchCount++;    
                }
                else{
                    break;
                }
                
            }       
            if(matchCount == subslen){
                count++;
            }
        }
        
        return count;
        
    }
}
