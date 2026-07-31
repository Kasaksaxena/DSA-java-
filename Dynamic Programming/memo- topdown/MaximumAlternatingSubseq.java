import java.util.*;
public class MaximumAlternatingSubseq {

    static long[][] dp;

    public static long maxAlternatingSum(int i , int even ,int[] nums) {

        int n = nums.length;

        if( n == 1){
            return nums[0];
        }

        

        if( i == n){
            return 0;
        }

        if(dp[i][even] != -1){
            return dp[i][even];
        }


        long skip = maxAlternatingSum(i+ 1, even ,nums);

        long pick ;

        if(even == 1){
            pick =  nums[i] + maxAlternatingSum(i +1 ,0 , nums);
        }else{
            pick =  -nums[i] + maxAlternatingSum(i +1 ,1 , nums);

        }

        dp[i][even] = Math.max(pick , skip);


    return dp[i][even];



    
    }
    public static void main(String[] args) {

        int[] nums = {4, 2, 5, 3};

        dp = new long[nums.length][2];

        for (int i = 0; i < nums.length; i++) {
            Arrays.fill(dp[i], -1);
        }

        System.out.println(maxAlternatingSum(0, 1, nums));
    }
}
