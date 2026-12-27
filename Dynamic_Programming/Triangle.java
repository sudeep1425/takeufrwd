package Dynamic_Programming;

import java.util.Arrays;
import java.util.List;

public class Triangle {
    // Recursive Approach
    public int minimumTotarl(List<List<Integer>> triangle) {
        int n = triangle.size();
        return f(0,0,n,triangle);
    }
    static int f(int i,int j,int n,List<List<Integer>> l){
        if(i==n-1)return l.get(n-1).get(j);
        int down = l.get(i).get(j)+f(i+1,j,n,l);
        int dia = l.get(i).get(j)+f(i+1,j+1,n,l);
        return Math.min(down,dia);
    }


    // Memoization Approach
    // TC -> O(NxN)
    // SC -> O(N)+O(NxN)
    public int minimeumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int dp[][] = new int[n+1][n+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return f(0,0,n,triangle,dp);
    }
    static int f(int i,int j,int n,List<List<Integer>> l,int[][] dp){
        if(i==n-1)return l.get(n-1).get(j);
        if(dp[i][j]!=-1)return dp[i][j];
        int down = l.get(i).get(j)+f(i+1,j,n,l,dp);
        int dia = l.get(i).get(j)+f(i+1,j+1,n,l,dp);
        return dp[i][j] = Math.min(down,dia);
    }



    // Tabulation Approach
    // TC -> O(NxN)
    // SC -> O(NxN)
    public int minimurmTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int dp[][] = new int[n+1][n+1];
        for(int i=0;i<n;i++){
            dp[n-1][i] = triangle.get(n-1).get(i);
        }
        for(int i = n-2;i>=0;i--){
            for(int j = i;j>=0;j--){
                int up = triangle.get(i).get(j)+dp[i+1][j];
                int down = triangle.get(i).get(j)+dp[i+1][j+1];
                dp[i][j] = Math.min(up,down);
            }
        }
        return  dp[0][0];
    }



    // Space Optimized
    // TC ->O(NxN)
    // SC ->O(N)
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int dp[] = new int[n+1];
        for(int i=0;i<n;i++){
            dp[i] = triangle.get(n-1).get(i);
        }
        for(int i = n-2;i>=0;i--){
            int temp[] = new int[n+1];
            for(int j = i;j>=0;j--){
                int up = triangle.get(i).get(j)+dp[j];
                int down = triangle.get(i).get(j)+dp[j+1];
                temp[j] = Math.min(up,down);
            }
            dp = temp;
        }
        return  dp[0];
    }
}


