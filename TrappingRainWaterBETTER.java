import java.util.Arrays;

/**
 * TrappingRainWaterBETTER
 */
public class TrappingRainWaterBETTER {

    public static void main(String[] args) {
        int[] height = { 2, 0, 4, 1, 0, 3, 1 };
        int len = height.length;
        int units = 0;
        int[] maxL = new int[len];
        int[] maxR = new int[len];
        maxR[len - 1] = height[len - 1];

        // precompute maxL
        for (int i = 0; i < len; i++) {
            if (i == 0) {
                maxL[i] = height[i];
            } else {
                maxL[i] = Math.max(maxL[i - 1], height[i]);
            }
        }
        // precompute maxR
        for (int i = len - 2; i >= 0; i--) {
            maxR[i] = Math.max(maxR[i + 1], height[i]);
        }

        // settle the water
        for (int i = 0; i < maxR.length; i++) {
            units += Math.max(0, Math.min(maxL[i], maxR[i]) - height[i]);
        }

        System.out.println(Arrays.toString(maxL));
        System.out.println(Arrays.toString(maxR));
        System.out.println(units);
    }
}
