package Dynamic_Programming;

import java.util.Arrays;

public class SubSetWithSumK {

    // Recursive Approach
    
    public boolean isSubsetSum(int[] arr, int target) {
        return f(arr.length-1,arr,target);
    }

    public static boolean f(int idx,int[] a,int k){
        if(idx == 0){
            if(a[0]==k){
                return true;
            }else{
                return false;
            }
        }
        if(k==0)return true;
        boolean take = false;
        if(a[idx]<k){
            take = f(idx-1,a,k-a[idx]);
        }
        boolean untake = f(idx-1,a,k);
        return take||untake;
    }




    // Memoization Approach
    // TC -> O(NxM)
    // SC -> O(N)+
    public boolean isSubseetSum(int[] arr, int target) {
        int dp[][] = new int[arr.length+1][target+1];
        for(int i=0;i<arr.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return f(arr.length-1,arr,target,dp);
    }

    public static boolean f(int idx,int[] a,int k,int[][] dp){
        if(k==0)return true;
        if(idx == 0){
            if(a[0]==k){
                return true;
            }else{
                return false;
            }
        }
        if(dp[idx][k]!=-1){
            return dp[idx][k]==1;
        }
        
        boolean take = false;
        if(a[idx]<=k){
            take = f(idx-1,a,k-a[idx],dp);
        }
        boolean untake = f(idx-1,a,k,dp);
        dp[idx][k] = ( take||untake)?1:0;
        return take||untake;

    }



    // Tabulation Approach
    // TC -> O()
    // SC -> 
    public boolean isSuebsetSum(int[] arr, int target) {
        int n = arr.length;
        boolean[][] dp = new boolean[n+1][target+1];
        for(int i=0;i<n;i++){
            dp[i][0] = true;
        }
        if(arr[0]<=target){
            dp[0][arr[0]]=true;
        }
        for(int i = 1;i<n;i++){
            for(int j = 1;j<=target;j++){
                boolean untake = dp[i-1][j];
                boolean take = false;
                if(arr[i]<=j){
                    take = dp[i-1][j-arr[i]];
                }
                dp[i][j] = take||untake;
            }
        }
        return dp[n-1][target];
    }



// Space Optimization

    public boolean isSurbsetSum(int[] arr, int target) {
        int n = arr.length;
        boolean[] dp = new boolean[target+1];
        
        dp[0] = true;
        
        if(arr[0]<=target){
            dp[arr[0]]=true;
        }
        for(int i = 1;i<n;i++){
            boolean[] temp = new boolean[target+1];
            temp[0] = true;
            for(int j = 1;j<=target;j++){
                boolean untake = dp[j];
                boolean take = false;
                if(arr[i]<=j){
                    take = dp[j-arr[i]];
                }
                temp[j] = take||untake;
            }
            dp = temp;
        }
        return dp[target];
    }

}










