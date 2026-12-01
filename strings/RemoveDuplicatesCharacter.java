public class RemoveDuplicatesCharacter {
    public static void main(String[] args) {
        System.out.println(removeDuplicates("banana"));
    }

    public static String removeDuplicates(String str) {
        int len = str.length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            char c = str.charAt(i);
            boolean isCharPresent = false;

            for(int k=0; k<i;k++){
                if(c == str.charAt(k)){
                    isCharPresent = true;
                    break;
                }
            }
            if(!isCharPresent){
                sb.append(c);
            }

        }
        return sb.toString();
    }

}
