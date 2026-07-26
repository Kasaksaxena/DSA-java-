// lc 628 

class MaxProductOfThreeNo{

    static int product(int[] nums){
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;

        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        for(int num : nums){
            // Update largest three
            if (num >= max1) {
                max3 = max2;
                max2 = max1;
                max1 = num;
            } else if (num >= max2) {
                max3 = max2;
                max2 = num;
            } else if (num >= max3) {
                max3 = num;
            }

            // Update smallest two
            
            if( min1 < num){
                min2 = min1;
                min1 = num;
            }else if(min2 < num){
                min2 = num;
            }
            
            
            
        }
    return Math.max(max1 * max2 * max3,
            max1 * min1 * min2);
}

    public static void main(String[] args){
        int[] num1 = {1,2,3};
        int[] num2 = {-1,-2,-3 ,4};

        int ans1 = product(num1);
        int ans2 = product(num2);

        System.out.println(ans1);
        System.out.println(ans2);
}


}

