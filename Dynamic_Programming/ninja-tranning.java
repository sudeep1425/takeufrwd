// Recursive approach
class Solution {
    public int ninja-tranning(int[][] matrix) {
        int n = matrix.length;
        if(n==0)return 0;
        return f(n-1,3,matrix);

    }
    public int f(int idx,int last,int[][] a){
        int n = a.length;
        if(idx == 0){
            int maxi=0;
            for(int i=0;i<3;i++){
                if(i!=last){
                    maxi = Math.max(maxi,a[idx][i]);
                }
            }
            return maxi;
        }
        int maxi=0;
        for(int i=0;i<3;i++){
            int points = 0;
            if(i!=last){
                points = a[idx][i]+f(idx-1,i,a);
            }
            maxi = Math.max(maxi,points);
        }
        return maxi;
    }
}



// memoization approach
// TC -> O(4N)x3
// SC -> O(N)+O(Nx4)
class Solution {
    public int ninjaTraining(int[][] matrix) {
        int n = matrix.length;
        if(n==0)return 0;
        int[][] dp = new int[n+1][4];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return f(n-1,3,matrix,dp);

    }
    public int f(int idx,int last,int[][] a,int[][] dp){
        int n = a.length;
        if(idx == 0){
            int maxi=0;
            for(int i=0;i<3;i++){
                if(i!=last){
                    maxi = Math.max(maxi,a[idx][i]);
                }
            }
            return maxi;
        }
        if(dp[idx][last]!=-1)return dp[idx][last];
        int maxi=0;
        for(int i=0;i<3;i++){
            int points = 0;
            if(i!=last){
                points = a[idx][i]+f(idx-1,i,a,dp);
            }
            maxi = Math.max(maxi,points);
        }
        return dp[idx][last] = maxi;
    }
}




// tablulation approach
// TC -> O(4x3xN)
// SC -> O(4N)
class Solution {
    public int ninjaTraining(int[][] matrix) {
        int n = matrix.length;
        if(n==0)return 0;
        dp[0][0] = Math.max(matrix[0][1],matrix[0][2]);
        dp[0][1] = Math.max(matrix[0][0],matrix[0][2]);
        dp[0][2] = Math.max(matrix[0][0],matrix[0][1]);
        dp[0][3] = Math.max(matrix[0][0],Math.max(matrix[0][1],matrix[0][2]));
        for(int day=1;day<n;day++){
            for(int last=0;last<4;last++){
                dp[day][last]=0;
                for(int i=0;i<3;i++){
                    if(i!=last){
                        int points = arr[day][i]+dp[day-1][i];
                        dp[day][last]=Math.max(dp[day][last],points);
                    }
                }
            }
        }
        return dp[n-1][3];
    }
}




// Space Optimization
// TC -> O(4x3xN)
// SC -> O(4)
class Solution {
    public int ninjaTraining(int[][] matrix) {
        int n = matrix.length;
        if(n==0)return 0;
        dp[0] = Math.max(matrix[0][1],matrix[0][2]);
        dp[1] = Math.max(matrix[0][0],matrix[0][2]);
        dp[2] = Math.max(matrix[0][0],matrix[0][1]);
        dp[3] = Math.max(matrix[0][0],Math.max(matrix[0][1],matrix[0][2]));
        for(int day=1;day<n;day++){
            int temp[] = new int[4];
            for(int last=0;last<4;last++){
                dp[day][last]=0;
                for(int i=0;i<3;i++){
                    if(i!=last){
                        int points = arr[day][i]+dp[i];
                        temp[last]=Math.max(temp[last],points);
                    }
                }
            }
            dp = temp;
        }
        return dp[n-1][3];
    }
}