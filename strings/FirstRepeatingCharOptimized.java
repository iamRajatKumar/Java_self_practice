public class FirstRepeatingCharOptimized {
    public static void main(String[] args) {
        System.out.println(firstRepeatingChar("banana"));
    }

    public static Character firstRepeatingChar(String str){
        int len = str.length();
        for(int i=0; i<len; i++){
            char c = str.charAt(i);
            for(int j=i+1; j<len; j++){
                if(str.charAt(j) == c)
                    return c;
            }
        }
        return null;
    }
}
