import java.util.Arrays;

public class ValidTriangleBRUTE {
    public static void main(String[] args) {
        int[] nums = { 4, 5, 3, 2, 4 };
        int count = 0;
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));

        for (int i = 0; i < nums.length - 2; i++) {
            for (int j = i + 1; j < nums.length - 1; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    if (nums[i] + nums[j] > nums[k]) {
                        count++;
                    }
                }
            }
        }
        System.out.println(count);
    }
}
