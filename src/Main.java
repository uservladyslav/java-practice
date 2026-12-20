import java.util.HashMap;
import java.util.Map;

public class Main {

    public static boolean containsDuplicate(int[] nums) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++){
            int x = nums[i];
            if (seen.containsKey(x)){
                return true;
            }
            seen.put(x, 1);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 1};
        int[] b = {1, 2, 3, 4};

        System.out.println(containsDuplicate(a)); // должно быть true
        System.out.println(containsDuplicate(b)); // должно быть false
    }
}
