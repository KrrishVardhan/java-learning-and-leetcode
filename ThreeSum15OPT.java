import java.util.Arrays;

public class ThreeSum15OPT {
    public static void main(String[] args) {
        int[] nums = { -1, 0, 1, 2, -1, -4 };
        Arrays.sort(nums);
        int max = nums.length;
        System.out.println(Arrays.toString(nums));

        for (int i = 0; i < max - 2; i++) {
            int left = i + 1;
            int right = max - 1;
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    System.out.println("Found -> " + nums[i] + nums[left] + nums[right]);
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else if (sum > 0) {
                    right--;
                }
            }
        }
    }
}
