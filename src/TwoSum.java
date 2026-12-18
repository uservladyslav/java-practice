import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
public class TwoSum {
    public int[] twoSum(int[] nums, int target) {

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        TwoSum solution = new TwoSum();
        int[] nums = new int[]{1, 7, 8, 11, 15};
        int target = 26;
        int[] result = solution.twoSum(nums, target);
        System.out.println(result[0] + " " + result[1]);
        System.out.println(Arrays.toString(result));
    }
}
*/
public class TwoSum {
    public int[] twoSumFast(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        TwoSum solution = new TwoSum();
        int[] nums = new int[]{1, 7, 8, 11, 15};
        int target = 26;
        int[] result = solution.twoSumFast(nums, target);
        System.out.println(Arrays.toString(result));
    }
}