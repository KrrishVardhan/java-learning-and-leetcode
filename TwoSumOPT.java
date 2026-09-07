import java.util.*;

/**
 * TwoSumOPT
 */
public class TwoSumOPT {
    public static void main(String[] args) {
        int[] nums = { 3, 8, 2, 5 };
        int target = 10;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (map.containsKey(need)) {
                System.out.println(map.get(need) + "," + i);
            }
            map.put(nums[i], i);
        }
    }
}
