import java.util.Arrays;

public class CoinChange {

    // Recursion
    public int coinChange(int[] coins, int amount) {
        if(amount == 0)return 0;
        int ans = f(coins,amount,coins.length-1);
        return ans >= (int)1e9?-1:ans;
    }
    static int f(int[] a,int k,int idx){
        if(idx == 0){
            if((k%a[idx])==0)return k/a[idx];
            else return (int)1e9;
        }
        int nottake = f(a,k,idx-1);
        int take = (int)1e9;
        if(a[idx]<=k){
            take = 1 + f(a,k-a[idx],idx);
        }
        return Math.min(take,nottake);
    }



    // Memoization
    public int coinChange(int[] coins, int amount) {
        if(amount == 0)return 0;
        int[][] dp = new int[coins.length][amount+1];
        for(int i = 0;i<coins.length;i++){
            Arrays.fill(dp[i],-1);
        }
        int ans = f(coins,amount,coins.length-1,dp);
        return ans >= (int)1e9?-1:ans;
    }
    static int f(int[] a,int k,int idx,int[][] dp){
        if(idx == 0){
            if((k%a[idx])==0)return k/a[idx];
            else return (int)1e9;
        }
        if(dp[idx][k]!=-1)return dp[idx][k];
        int nottake = f(a,k,idx-1,dp);
        int take = (int)1e9;
        if(a[idx]<=k){
            take = 1 + f(a,k-a[idx],idx,dp);
        }
        return dp[idx][k] = Math.min(take,nottake);
    }


    // Tabulation
    public int coinChange(int[] coins, int amount) {
        if(amount == 0)return 0;
        int[][] dp = new int[coins.length][amount+1];
        for(int i = 0;i<=amount;i++){
            if(i%coins[0]==0){
                dp[0][i] = i/coins[0];
            }else{
                dp[0][i] = (int)1e9;
            }
        }
        for(int i = 1;i<coins.length;i++){
            for(int j = 0;j<=amount;j++){
                int nottake = dp[i-1][j];
                int take = (int)1e9;
                if(coins[i]<=j){
                    take = 1 + dp[i][j-coins[i]];
                }
                dp[i][j] = Math.min(take,nottake);
            }
        }
        return dp[coins.length-1][amount] >= (int)1e9?-1:dp[coins.length-1][amount];
    }
    
 


    // Tabulation
    public int change(int amount, int[] coins) {
        int dp[][] = new int[coins.length][amount+1];
        for(int i = 0;i<=amount;i++){
            if(i%coins[0] == 0){
                dp[0][i] = 1;
            }
            else{
                dp[0][i] = 0;
            }
        }
        for(int i = 1;i<coins.length;i++){
            for(int j = 0;j<=amount;j++){
                int untake = dp[i-1][j];
                int take = 0;
                if(coins[i]<=j){
                    take = dp[i][j-coins[i]];
                }
                dp[i][j] =  take+untake;
            }
        }
        return dp[coins.length-1][amount];
    }
    


    
}
