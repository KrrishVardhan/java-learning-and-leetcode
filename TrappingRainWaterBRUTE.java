import java.util.Arrays;

/**
 * TrappingRainWaterBRUTE
 */
public class TrappingRainWaterBRUTE {

    public static void main(String[] args) {
        int[] height = { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 };
        int units = 0;
        System.out.println(Arrays.toString(height));

        // logic
        for (int i = 0; i < height.length; i++) {
            int maxL = 0, maxR = 0;
            for (int j = 0; j <= i; j++) {
                maxL = Math.max(maxL, height[j]);
            }
            for (int k = i; k < height.length; k++) {
                maxR = Math.max(maxR, height[k]);
            }
            int cap = Math.min(maxL, maxR);
            units += Math.max(0, cap - height[i]);
        }

        System.out.println(units);
    }

}
