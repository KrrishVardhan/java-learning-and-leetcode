import java.util.Arrays;

public class ThreeSum15BRUTE {
    public static void main(String[] args) {
        int[] nums = { -1, 0, 1, 2, -1, -4 };
        Arrays.sort(nums);
        int i, j, k;

        System.out.println(Arrays.toString(nums));
        int max = nums.length;
        for (i = 0; i < max - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            for (j = i + 1; j < max - 1; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }
                for (k = j + 1; k < max; k++) {
                    if (k > j + 1 && nums[k] == nums[k - 1]) {
                        continue;
                    }
                    if (nums[i] + nums[j] + nums[k] == 0) {
                        System.out.println("Found -> " + nums[i] + nums[j] + nums[k]);
                    }
                }
            }
        }
    }
}
