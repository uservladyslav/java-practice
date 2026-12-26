import java.util.HashMap;
import java.util.Map;

public class FirstUniqueChar {

    public static int firstUniqChar(String s) {
        Map<Character, Integer> seen = new HashMap<>();
        int value = -1;
        for (int i = 0; i < s.length(); i++){
           Character word = s.charAt(i);
           seen.put(word, seen.getOrDefault(word, 0) + 1);
        }

        for (int i = 0; i < s.length(); i++){
            Character word = s.charAt(i);
            if (seen.get(word) == 1){
                return i;
            }
        }
        return value;
    }
    public static void main(String[] args) {
        System.out.println(firstUniqChar("leetcode"));     // 0
        System.out.println(firstUniqChar("loveleetcode")); // 2
        System.out.println(firstUniqChar("aabb"));         // -1
    }
}