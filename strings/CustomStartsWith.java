public class CustomStartsWith {
    public static void main(String[] args) {
        System.out.println(myStartsWith("programming", "pro"));
        System.out.println(myStartsWith("programming", "gram"));
        System.out.println(myStartsWith("hello", "he"));
        System.out.println(myStartsWith("hello", "hello"));
        System.out.println(myStartsWith("hello", "helloworld"));
        System.out.println(myStartsWith("hello", ""));
        System.out.println(myStartsWith("", ""));
        System.out.println(myStartsWith("","a" ));
        System.out.println(myStartsWith("Java", "java"));
        System.out.println(myStartsWith(null,"he"));
        System.out.println(myStartsWith("hello",null));
        
    }

    public static boolean myStartsWith(String str, String prefix) {

        if(str == null || prefix==null){
            throw new NullPointerException();
        }

        int slen = str.length();
        int prefixlen = prefix.length();
    
        if(prefixlen > slen) return false;

        for(int i = 0; i<prefixlen; i++){
            if(str.charAt(i) != prefix.charAt(i)){
                return false;
            }
        }
        return true;
    }
}