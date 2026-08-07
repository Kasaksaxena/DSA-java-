
import java.util.*;

class MaximumAlternatingSubsequenceSum {


        public  static long maxAlternatingSum(int[] nums) {

            int n = nums.length;

            long[][] dp = new long[n + 1][2];

            for (int i = n - 1; i >= 0; i--) {

                // Next chosen element is positive
                dp[i][0] = Math.max(
                        nums[i] + dp[i + 1][1],
                        dp[i + 1][0]);

                // Next chosen element is negative
                dp[i][1] = Math.max(
                        -nums[i] + dp[i + 1][0],
                        dp[i + 1][1]);
            }

            return dp[0][0];
        }
    

    public static void main(String[] args) {


        int[] nums = {4, 2, 5, 3};

        System.out.println(maxAlternatingSum(nums));
    }
}
