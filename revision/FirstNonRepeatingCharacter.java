package revision;

import java.util.HashMap;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        System.out.println(firstNonRepeatingCharacter("swiss"));
    }

    private static char firstNonRepeatingCharacter(String string) {
        int len = string.length();
        //optmized approach using hashmap
        HashMap<Character,Integer> map = new HashMap<>();
        
        for(int i = 0; i<len; i++){
            char c = string.charAt(i);
            map.put(c, map.getOrDefault(c, 0)+1);
        }
        for(int i=0; i<len; i++){
            char c = string.charAt(i);
            if(map.get(c) == 1){
                return c;
            }
        }
        
        return '#';
    }

}

// bruteforce appraoch.
// for(int i = 0; i<len; i++){
// int count = 0;
// char c = string.charAt(i);
// for(int j = 0; j<len; j++){
// char s = string.charAt(j);
// if(c == s){
// count++;
// }
// }
// if(count == 1){
// return c;
// }
// }
// return ' ';