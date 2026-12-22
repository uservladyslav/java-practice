import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {
    public static boolean isAnagram(String s, String t) {
        //Karta
        Map<Character, Integer> seen = new HashMap<>();
        // + 1 to map
        for (int i = 0; i < s.length(); i++) {
            if (s.length() < t.length()) {
                return false;
            } else {
                Character word = s.charAt(i);
                seen.put(word, seen.getOrDefault(word, 0) + 1);
            }
        }
        // - 1 exists values
        for (int i = 0; i < t.length(); i++) {
            Character word2 = t.charAt(i);
            seen.put(word2, seen.getOrDefault(word2, 0) - 1);
        }
        // all
        for (int count : seen.values()) {
            if (count == 0) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public static void main(String[] args) {


        System.out.println(isAnagram("listen", "silent")); // true
        System.out.println(isAnagram("rat", "car"));       // false
        System.out.println(isAnagram("aab", "ab"));        // false
    }
}
