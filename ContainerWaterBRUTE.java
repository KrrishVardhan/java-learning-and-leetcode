import java.util.Arrays;

public class ContainerWaterBRUTE {
    public static void main(String[] args) {
        int[] bars = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
        System.out.println(Arrays.toString(bars));

        int i, j;
        int max = 0;
        for (i = 0; i < bars.length - 1; i++) {
            for (j = i + 1; j < bars.length; j++) {
                int area = (j - i) * Math.min(bars[i], bars[j]);
                if (area > max) {
                    max = area;
                }
            }
        }
        System.out.println(max);
    }
}
