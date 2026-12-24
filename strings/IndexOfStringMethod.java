public class IndexOfStringMethod {
    public static void main(String[] args) {
        System.out.println(myIndexOf("java", 'a'));
    }

    public static int myIndexOf(String str, char target) {
        int len = str.length();
        for(int i=0; i<=len; i++){
            char c = str.charAt(i);
            if(c == target){
                return i;
            }
        } 
        return -1;

    }
}
