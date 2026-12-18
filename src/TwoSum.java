import java.util.Arrays;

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
