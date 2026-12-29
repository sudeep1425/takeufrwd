package Dynamic_Programming;

public class coinChange-ii {

    // Recursion
    public int change(int amount, int[] coins) {
        return f(coins.length-1,amount,coins);
    }
    static int f(int idx,int amount,int[] a){
        if(idx==0){
            if(amount%a[0]==0)return 1;
            else return 0;
        }
        int untake = f(idx-1,amount,a);
        int take = 0;
        if(a[idx]<=amount){
            take = f(idx,amount-a[idx],a);
        }
        return take+untake;
    }



    // Memoization 
    public int change(int amount, int[] coins) {
        int dp[][] = new int[coins.length][amount+1];
        for(int i =0;i<coins.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return f(coins.length-1,amount,coins,dp);
    }
    static int f(int idx,int amount,int[] a,int[][] dp){
        if(idx==0){
            if(amount%a[0]==0)return 1;
            else return 0;
        }
        if(dp[idx][amount]!=-1)return dp[idx][amount];
        int untake = f(idx-1,amount,a,dp);
        int take = 0;
        if(a[idx]<=amount){
            take = f(idx,amount-a[idx],a,dp);
        }
        return dp[idx][amount] =  take+untake;
    }


}
