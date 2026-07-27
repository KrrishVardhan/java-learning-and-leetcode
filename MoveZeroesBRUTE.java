import java.util.Arrays;

public class MoveZeroesBRUTE {
    public static void main(String[] args) {
        int[] nums = { 0, 1, 0, 3, 12 };
        int max = nums.length;
        int[] aux = new int[max];
        int write = 0;

        System.out.println(Arrays.toString(nums));
        for (int i = 0; i < max; i++) {
            if (nums[i] != 0) {
                aux[write] = nums[i];
                write++;
            }
        }
        for (int i = 0; i < max; i++) {
            nums[i] = aux[i];
        }
        System.out.println(Arrays.toString(nums));
    }
}
