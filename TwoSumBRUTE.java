import java.util.Arrays;

public class TwoSumBRUTE{
    public static void main(String[] args){

        int[] numbers = {2,7,11,15};
        int target = 9;

        /* 
         * BRUTE FORCE
         * for(int i = 0; i <= numbers.length - 2; i++){
            for(int j = i + 1; j <= numbers.length - 1; j++){
                if(numbers[i] + numbers[j] == target){
                    int[] ans = {i+1,j+1};
                    System.out.println(Arrays.toString(ans));
                }
            }
        } */

        // OPTIMISED
        int left = 0;
        int right = numbers.length - 1;
        int[] ans = null;

        while(left < right){
            int sum = numbers[left] + numbers[right];

            if (sum == target){
               ans = new int[]{left+1, right+1};
                break;
            }
            else if(sum > target){
                right --;
            }
            else if(sum < target){
                left ++;
            }
        }
        System.out.println(Arrays.toString(ans));
       
    }
}
