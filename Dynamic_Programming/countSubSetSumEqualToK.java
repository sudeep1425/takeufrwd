package Dynamic_Programming;

import java.util.Arrays;

public class countSubSetSumEqualToK {
    // Recursive Approach
    
    public int isSubsetSum(int[] arr, int k) {
        return f(arr.length-1,arr,k);
    }

    public static int f(int idx,int[] a,int k){
        if(idx == 0){
            if(a[0]==k){
                return 1;
            }else{
                return 0;
            }
        }
        if(k==0)return 1;
        int take = 0;
        if(a[idx]<k){
            take = f(idx-1,a,k-a[idx]);
        }
        int untake = f(idx-1,a,k);
        return (take+untake)%1000000007;
    }




    // Memoization Approach
    // TC -> O(NxM)
    // SC -> O(N)+
    public int isSubseetSum(int[] arr, int k) {
        int dp[][] = new int[arr.length+1][k+1];
        for(int i=0;i<arr.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return f(arr.length-1,arr,k,dp);
    }

    public static int f(int idx,int[] a,int k,int[][] dp){
        if(k==0)return 1;
        if(idx == 0){
            if(a[0]==k){
                return 1;
            }else{
                return 0;
            }
        }
        if(dp[idx][k]!=-1){
            // return dp[idx][k]==1;
        }
        
        int take = 0;
        if(a[idx]<=k){
            take = f(idx-1,a,k-a[idx],dp);
        }
        int untake = f(idx-1,a,k,dp);
        dp[idx][k] = ( take+untake)%1000000007;
        return take+untake;

    }



    // Tabulation Approach
    // TC -> O()
    // SC -> 
    public int isSuebsetSum(int[] arr, int k) {
        int n = arr.length;
        int[][] dp = new int[n+1][k+1];
        for(int i=0;i<n;i++){
            dp[i][0] = 1;
        }
        if(arr[0]<=k){
            dp[0][arr[0]]=1;
        }
        for(int i = 1;i<n;i++){
            for(int j = 1;j<=k;j++){
                int untake = dp[i-1][j];
                int take = 0;
                if(arr[i]<=j){
                    take = dp[i-1][j-arr[i]];
                }
                dp[i][j] = (take+untake)%1000000007;
            }
        }
        return dp[n-1][k];
    }



// Space Optimization

    public int isSurbsetSum(int[] arr, int k) {
        int n = arr.length;
        int[] dp = new int[k+1];
        
        dp[0] = 1;
        
        if(arr[0]<=k){
            dp[arr[0]]=1;
        }
        for(int i = 1;i<n;i++){
            int[] temp = new int[k+1];
            temp[0] = 1;
            for(int j = 1;j<=k;j++){
                int untake = dp[j];
                int take = 0;
                if(arr[i]<=j){
                    take = dp[j-arr[i]];
                }
                temp[j] = (take+untake)%1000000007;
            }
            dp = temp;
        }
        return dp[k];
    }

}
