import java.util.Arrays;

/**
 * TrappingRainWaterOPT
 */
public class TrappingRainWaterOPT {
    public static void main(String[] args) {
        int[] height = { 2, 0, 4, 1, 0, 3, 1 };
        int len = height.length;
        int lMax = 0, rMax = 0, units = 0;
        int left = 0, right = len - 1;

        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] > lMax) {
                    lMax = height[left];
                }
                units += lMax - height[left];
                left++;
            } else {
                if (height[right] > rMax) {
                    rMax = height[right];
                }
                units += rMax - height[right];
                right--;
            }
        }

        System.out.println(units);
    }
}
