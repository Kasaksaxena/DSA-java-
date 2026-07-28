public class HouseRobber2 {

    static int robsearch(int[] nums , int start , int end){
        int n = nums.length;

        int[] dp = new int[n];

        dp[start] = nums[start];
        dp[start + 1] = Math.max( nums[start] , nums[start + 1]);

        for(int i = start + 2 ; i <= end ; i++){
            dp[i] = Math.max(nums[i] + dp[i-2] , dp[i-1]);
        }
    return dp[end];

    }

    static int rob(int[] nums){
        int n = nums.length;

        if(n ==1){
            return nums[0];
        }

        int case1 = robsearch(nums , 0 , n-2);
        int case2  = robsearch(nums, 1 ,n-1);

    return Math.max(case1 , case2);
    }

    public static void main(String[] args){

        int[] nums ={2,7,9,3,1};

        int ans = rob(nums);
        System.out.println(ans);
     }
    
    
}
