public class ContainerWaterOPT {
    public static void main(String[] args) {
        int[] bars = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
        int left, right;
        int max = 0;

        left = 0;
        right = bars.length - 1;
        while (left < right) {
            int area = (right - left) * Math.min(bars[left], bars[right]);
            max = Math.max(area, max);
            if (bars[left] <= bars[right]) {
                left++;
            } else {
                right--;
            }
        }
        System.out.println(max);
    }
}
