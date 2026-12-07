package tcs.arrays;

import java.util.*;

public class SellandBuystock {

    static int solve(int[] arr){
        int min_price = Integer.MAX_VALUE;
        int profit = 0;

        for(int a : arr){
            min_price = Math.min(min_price , a);
            profit = Math.max(profit ,a - min_price);
        }

    return profit;
    }


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] arr = new int[N];

        for(int i =0 ; i <N; i++){
            arr[i] = sc.nextInt();
        }

        int ans = solve(arr);

        System.out.print(ans);
    }

    
}
