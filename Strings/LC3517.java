// smallest palindromic rearrangement
public class LC3517 {

    public static String smallestPalindrome(String s) {

        int[] freq = new int[26];

        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }

        StringBuilder left = new StringBuilder();
        StringBuilder mid = new StringBuilder();

        for(int i =0 ; i < 26 ; i++){
            
            // left side
            for( int j =0 ; j < freq[i]/2; i++){
                left.append((char)(i + 'a'));
            }

            if( freq[i] % 2 == 1){
                mid.append((char)(i + 'a'));
            }
        }

        StringBuilder right = new StringBuilder(left).reverse();
    
    return left.toString() + mid.toString() + right.toString();

    }

    public static void main(String[] args){
        String s1 = "babab";
        String s2 = "daccad";

        System.out.println(smallestPalindrome(s1));
        System.out.println(smallestPalindrome(s2));

    }

    
}
