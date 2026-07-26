import java.util.Arrays;

public class ValidTriangleOPT {
    public static void main(String[] args) {
        int[] nums = { 4, 5, 3, 2, 4 };
        int count = 0;
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));

        for (int k = nums.length - 1; k >= 0; k--) {

            int left = 0, right = k - 1;
            while (left < right) {
                if (nums[left] + nums[right] > nums[k]) {
                    count += right - left;
                    right--;
                } else {
                    left++;
                }
            }

        }
        System.out.println(count);
    }
}
