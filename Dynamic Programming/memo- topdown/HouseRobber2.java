import java.util.*;

public class HouseRobber2{
    static int[] dp;

    static int rob(int[] nums){
        int n = nums.length;

        dp = new int[n];

        if( n == 1){
            return nums[0];
    }

        Arrays.fill(dp , -1);

        int case1 = solve( nums ,0 , n- 2);
        int case2 = solve( nums ,1 , n-1);
    
    return Math.max(case1, case2);


    }

    static int solve(int[] nums , int start , int end){

        if(end == start){
            return nums[start];
        }

        if(end < start){
            return 0;
        }

        if(dp[end] != -1){
            return dp[end];
        }

        int rob = nums[end] + solve( nums, start , end-2);
        int skip = solve( nums, start , end-1);
    
        dp[end] = Math.max(rob , skip);

    return dp[end];

    }

         public static void main(String[] args){

        int[] nums ={2,7,9,3,1};

        int ans = rob(nums);
        System.out.println(ans);
     }

}