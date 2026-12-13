public class ReverseString {
    public static void main(String[] args) {
        System.out.println(reverseString("Hello World"));
    }

    public static String reverseString(String str){
        int len = str.length()-1;
        StringBuilder sb = new StringBuilder();
        for(int i = len; i>=0; i--){
            char c = str.charAt(i);
            if(c == ' '){
                sb.append(' ');
            }
            else if(c != ' '){
                sb.append(c);
            }
            
            
        }
        return sb.toString();
        
    }

}   

