public class LIS300{

    public static int lengthOfLIS(int[] nums) {
        int n = nums.length;

        int[] dp = new int[n];


        for(int i =0; i <n;i++){
            dp[i] =1;

            for(int j = 0; j<i;j++){
                if(nums[j] < nums[i]){
                    dp[i] = Math.max(dp[i],dp[j] + 1);
                }
            }
        }
        int ans =0;
        for(int i : dp){
            ans = Math.max(ans , i);

        }
    return ans;


    }

    public static void main(String[] args){
        int[] arr ={10,9,2,5,3,7};

        int ans = lengthOfLIS(arr);

        System.out.println(ans);
    }
}