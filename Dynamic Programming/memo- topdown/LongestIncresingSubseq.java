import java.util.*;

public class LongestIncresingSubseq{
    static int[][] dp;

    public  static int lengthOfLIS(int[] nums) {
        int n = nums.length;

        dp = new int[n][n+1];

        for(int[] rows : dp){
            Arrays.fill(rows,-1);
        }
    return solve(nums, 0 ,-1);
    }

    public static int  solve(int[] nums ,int i , int prev){
        if(i == nums.length){
            return 0;
        }

        if(dp[i][prev+1] != -1){
            return dp[i][prev+1];
        }


        int skip  = solve(nums, i+1 , prev);

        int take =0;

        if(prev == -1 || nums[i] > nums[prev]){
            take = 1 + solve(nums ,i+ 1,i);
        }

        dp[i][prev+1] = Math.max(take,skip);

    return dp[i][prev+1];
    }

    public static void main(String[] args){
        int[] nums = {10,9,2,5,3,7,101,18};

        int ans = lengthOfLIS(nums);
        System.out.println(ans);
    }

}