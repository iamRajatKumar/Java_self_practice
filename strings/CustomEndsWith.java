public class CustomEndsWith {
    public static void main(String[] args) {
        System.out.println(myEndsWith("programming", "ing"));
    }

    public static boolean myEndsWith(String str, String suffix) {

        if (str == null || suffix == null)
            throw new NullPointerException();
        int strlen = str.length();
        int suffixlen = suffix.length();

        if (suffixlen > strlen)
            return false;

        for (int i = strlen - 1, j = suffixlen - 1; j >= 0; i--, j--) {
            if (str.charAt(i) != suffix.charAt(j)) {
                return false;
            }
        }
        return true;
    }
}
