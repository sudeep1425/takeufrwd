//leetcode 62. Unique Paths

//   Recursive
TC -> 
class Solution {
    public int uniquePaths(int m, int n) {
        return f(m-1,n-1);
    }
    public int f(int m,int n){
        if(m==0&&n==0)return 1;
        if(m<0||n<0)return 0;
        int up = f(m-1,n);
        int left = f(m,n-1);
        return up+left;
    }
}


// memoization
TC -> O(MxN)
SC -> O((M+1)x(N+1))
class Solution {
    int[][] dp = new int[m+1][n+1];
    public int f(int m,int n){
        if(m==0&&n==0)return 1;
        if(m<0||n<0)return 0;
        if(dp[m][n]!=-1)return dp[m][n];
        int up = f(m-1,n);
        int left = f(m,n-1);
        return dp[m][n] =  up+left;
    }
}



// tabulation
TC -> O(MxN)
SC -> O((M+1)x(N+1))
class Solution {
    public int f(int m,int n){
        int[][] dp = new int[m+1][n+1];
        dp[0][0] = 1;
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                dp[i][j] = dp[i-1][j]+dp[i][j+1];
            }
        }
        return dp[m-1][n-1];
    }
}


// tabulation
TC -> O(MxN)
SC -> O((M+1)x(N+1))
class Solution {
    public int f(int m,int n){
        int[] dp = new int[n+1];
        
        // dp[0][0] = 1;
        for(int i=1;i<m;i++){
            int[] temp = new int[n+1];
            for(int j=1;j<n;j++){
                if(i==0&&j==0){
                    temp[0]=1;
                    continue;
                }
                int up=0;
                int left =0;
                if(i>0)up = dp[j];
                if(j>0)left = dp[j-1];
                temp[j] = up+left;
            }
            dp = temp;
        }
        return dp[m-1][n-1];
    }
}




// Unique Path -ii
// the block contain the stones
// there will the blocked blocks
class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length,n = obstacleGrid[0].length;
        int[] dp = new int[n+1];
        for(int i=0;i<m;i++){
            int[] temp = new int[n+1];
            for(int j=0;j<n;j++){
                if(j>=0&&i>=0&&obstacleGrid[i][j]==1){
                    temp[j] = 0;
                    continue;
                }else if(j==0&&i==0){
                    temp[0]=1;
                    continue;
                }else{
                    int up =0;
                    int left =0;
                    if(i>0){
                        up = dp[j];
                    }
                    if(j>0){
                        left = temp[j-1];
                    }
                    temp[j] = up+left;
                }
            }
            dp = temp;
        }
        return dp[n-1];
    }
}