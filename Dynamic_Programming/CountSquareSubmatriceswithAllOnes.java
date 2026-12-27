package Dynamic_Programming;

public class CountSquareSubmatriceswithAllOnes {



    // Tabulation.
    public int countSqu1ares(int[][] matrix) {
        int n = matrix.length;
        int sum =0;
        int m = matrix[0].length;
        int[][] dp = new int[n][m];
        for(int i=0;i<n;i++){
            dp[i][0] = matrix[i][0];
            sum += dp[i][0];
        }
        for(int i = 0;i<m;i++){
            dp[0][i] = matrix[0][i];
            sum += dp[0][i];
        }
        
        for(int i = 1;i<n;i++){
            for(int j = 1;j<m;j++){
                if(matrix[i][j]==1){
                    dp[i][j] = 1+Math.min(dp[i-1][j],Math.min(dp[i-1][j-1],dp[i][j-1]));
                }else{
                    dp[i][j] = Math.min(dp[i-1][j],Math.min(dp[i-1][j-1],dp[i][j-1]));
                }
                sum += dp[i][j];
            }
        }
        return sum-dp[0][0];
    }









    // Space Optimization
    public int countSquares(int[][] matrix) {
        int n = matrix.length;
        int sum =0;
        int m = matrix[0].length;
        int[] dp = new int[m];
        for(int i = 0;i<m;i++){
            dp[i] = matrix[0][i];
            sum += dp[i];
        }
        
        for(int i = 1;i<n;i++){
            int temp[] = new int[m];
            temp[0] = matrix[i][0];
            sum += temp[0];
            for(int j = 1;j<m;j++){
                if(matrix[i][j]==1){
                    temp[j] = 1+Math.min(dp[j],Math.min(dp[j-1],temp[j-1]));
                }else{
                    temp[j] = 0;
                }
                sum += temp[j];
            }
            dp = temp;
        }
        return sum;
    }

}
