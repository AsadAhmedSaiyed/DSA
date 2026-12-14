package Contests.Weekly532;

import java.util.Arrays;

public class Q1 {
    private boolean checkPrime(int n){
        if(n <= 1) return false;
        for(int i=2;i*i<=n;i++){
            if(n % i == 0) return false;
        }
        return true;
    }

    public int longestGoodSubsequence(int[] nums) {
        int ans = 1;
        int dp[] = new int[nums.length];
        Arrays.fill(dp, 1);
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<i;j++){
                if(checkPrime(i-j)){
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}
