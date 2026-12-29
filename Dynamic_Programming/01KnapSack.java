package Dynamic_Programming;

public class 01KnapSack {


    // Recursion
    // O(2^n)
    public int knapsack01(int[] wt, int[] val, int n, int W) {
        return f(wt,val,n-1,n,W);
    }
    static int f(int[] wt,int[] val,int idx,int n,int w){
        if(idx==0){
            if(wt[0]<=w)return val[0];
            else return 0;
        }
        int not = f(wt,val,idx-1,n,w);
        int take = Integer.MIN_VALUE;
        if(wt[idx]<=w){
            take = val[idx]+f(wt,val,idx-1,n,w-wt[idx]);
        }
        return Math.max(not,take);
    }





    // Memoization
    public int knapsack01(int[] wt, int[] val, int n, int W) {
        int dp[][] = new int[n][W+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return f(wt,val,n-1,n,W,dp);
    }
    static int f(int[] wt,int[] val,int idx,int n,int w,int[][] dp){
        if(idx==0){
            if(wt[0]<=w)return val[0];
            else return 0;
        }
        if(dp[idx][w] != -1)return dp[idx][w];
        int not = f(wt,val,idx-1,n,w,dp);
        int take = Integer.MIN_VALUE;
        if(wt[idx]<=w){
            take = val[idx]+f(wt,val,idx-1,n,w-wt[idx],dp);
        }
        return dp[idx][w] = Math.max(not,take);
    }



    // Tabulation
    public int knapsa3ck01(int[] wt, int[] val, int n, int W) {
        int dp[][] = new int[n][W+1];
        for(int i = wt[0];i<=W;i++){
            dp[0][i] = val[0];
        }
        for(int i = 1;i<n;i++){
            for(int j = 0;j<=W;j++){
                int untake = dp[i-1][j];
                int take = Integer.MIN_VALUE;
                if(wt[i]<=j){
                    take = val[i]+dp[i-1][j-wt[i]];
                }
                dp[i][j] = Math.max(take,untake);
            }
        }
        return dp[n-1][W];
    }



    // Space Optimised
    public int knapsack01(int[] wt, int[] val, int n, int W) {
        int dp[] = new int[W+1];
        for(int i = wt[0];i<=W;i++){
            dp[i] = val[0];
        }
        for(int i = 1;i<n;i++){
            int temp[] = new int[W+1];
            for(int j = 0;j<=W;j++){
                int untake = dp[j];
                int take = Integer.MIN_VALUE;
                if(wt[i]<=j){
                    take = val[i]+dp[j-wt[i]];
                }
                temp[j] = Math.max(take,untake);
            }
            dp = temp;
        }
        return dp[W];
    }

}
