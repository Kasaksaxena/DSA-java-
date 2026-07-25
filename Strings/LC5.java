import java.util.*;

 public class LC5{
    static int start =0 ;
    static int maxlen =0;

    static String LongestPalindromicString(String s){

        for(int  i=0 ; i < s.length(); i++){
            expand(s , i ,i);
            expand(s ,i, i+1);
        }
    return s.substring(start , start + maxlen);

    }

    static void expand(String s , int left , int right){

        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            if(right - left + 1 > maxlen){
                maxlen = right - left + 1;
                start = left;
            }
            left--;
            right++;

        }

    }

    public static void main(String[] args){
        String s1 = "babad";
        System.out.println(LongestPalindromicString(s1));

       // System.out.println(Arrays.toString(LongestPalindromicString(s2)));  WRONG



    }
}