public class HouseRobber2 {

    static int robsearch(int[] nums , int start , int end){
        int n = nums.length;


        int prev2 = nums[start];
        int prev1 = Math.max( nums[start] , nums[start + 1]);

        for(int i = start + 2 ; i <= end ; i++){
            int curr = Math.max(nums[i] + prev2 , prev1);
            prev2 = prev1;
            prev1 = curr;
        }
    return prev1;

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
