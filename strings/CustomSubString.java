public class CustomSubString {
    public static void main(String[] args) {
        System.out.println(mySubstring("java", 5, 5));
    }

    public static String mySubstring(String str, int beginIndex, int endIndex) {
        if (str == null) {
            throw new NullPointerException();
        }
    
        if (beginIndex < 0 || endIndex > str.length() || beginIndex > endIndex) {
            throw new StringIndexOutOfBoundsException();
        }
        

        StringBuilder sb = new StringBuilder();
        for (int i = beginIndex; i < endIndex; i++) {
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }
}
