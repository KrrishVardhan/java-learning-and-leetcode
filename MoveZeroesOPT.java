import java.util.Arrays;

public class MoveZeroesOPT {
    public static void main(String[] args) {
        int[] nums = { 0, 1, 0, 3, 12 };
        int slowWala = 0, fastWala;

        for (fastWala = 0; fastWala < nums.length; fastWala++) {
            if (nums[fastWala] != 0) {
                // swap krenge nums[slowWala] -> nums[fastWala] se
                int temp = nums[slowWala];
                nums[slowWala] = nums[fastWala];
                nums[fastWala] = temp;

                slowWala++;
            }
        }
        System.out.println(Arrays.toString(nums));
    }
}
