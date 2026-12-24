public class LastOccuringCharacter {

    public static void main(String[] args) {
        System.out.println(findLastOccurChar("aaaaa", 'a'));
    }
     public static int findLastOccurChar(String str, char target) {
        int len = str.length();
        int charoccur = -1;
        for(int i=0; i<len; i++){
            char c = str.charAt(i);
            if(c == target){
                charoccur = i;
                continue;
            }
        } 
        return charoccur;

    }
}
