package Dynamic_Programming;

import java.util.Arrays;

public class cherryPickup {

    // Recursive Approach
    // TC -> O(3^nx3^m)
    // SC -> O(N)
    public int cherrryPickup(int[][] grid) {
        int m = grid[0].length;
        return f(0,0,m-1,grid);
    }
    

    public static int f(int i,int j1,int j2,int[][] a){
        int n = a.length,m = a[0].length;
        if(j1<0||j1>=m||j2<0||j2>=m)return (int)-1e8;
        if(i==n-1){
            if(j1==j2){
                return a[i][j1];
            }else{
                return a[i][j1]+a[i][j2];
            }
        }
        int maxi =Integer.MIN_VALUE;
        for(int dj1 = -1;dj1<=1;dj1++){
            for(int dj2 = -1;dj2<=1;dj2++){
                int nj1 = j1+dj1,nj2 = j2+dj2;
                int value =0;
                if((nj1>=0)&&(nj1<m)&&(nj2>=0)&&(nj2<m)){
                    if(j1==j2){
                        value = a[i][j1];
                    }else{
                        value = a[i][j1]+a[i][j2];
                    }
                    value += f(i+1,nj1,nj2,a);
                    maxi = Math.max(maxi,value);
                }
            }
        }
        return maxi;
    }




    // memoization Approach
    // TC -> O(NxM)x9  //9 is for the 2 loops inside the f()
    // SC -> O(NxMxM)
    public int cherr2yPickup(int[][] grid) {
        int n = grid.length,m = grid[0].length;
        int dp[][][] = new int[n+1][m+1][m+1];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return f1(0,0,m-1,dp,grid);
    }
    

    public static int f1(int i,int j1,int j2,int[][][] dp,int[][] a){
        int n = a.length,m = a[0].length;
        if(j1<0||j1>=m||j2<0||j2>=m)return (int)-1e8;
        if(i==n-1){
            if(j1==j2){
                return a[i][j1];
            }else{
                return a[i][j1]+a[i][j2];
            }
        }
        
        if(dp[i][j1][j2]!=-1)return dp[i][j1][j2];
        int maxi =Integer.MIN_VALUE;
        for(int dj1 = -1;dj1<=1;dj1++){
            for(int dj2 = -1;dj2<=1;dj2++){
                int nj1 = j1+dj1,nj2 = j2+dj2;
                int value =0;
                if((nj1>=0)&&(nj1<m)&&(nj2>=0)&&(nj2<m)){
                    if(j1==j2){
                        value = a[i][j1];
                    }else{
                        value = a[i][j1]+a[i][j2];
                    }
                    value += f1(i+1,nj1,nj2,dp,a);
                    maxi = Math.max(maxi,value);
                }
            }
        }
        return dp[i][j1][j2] = maxi;
    }




    // Tabulation Approach
    // TC -> O(NxMxM)x9
    // SC -> O(NxMxM)

    public int cher5ryPickup(int[][] grid) {
        int n = grid.length,m = grid[0].length;
        int dp[][][] = new int[n+1][m+1][m+1];
        for(int i=0;i<m;i++){
            for(int j = 0;j<m;j++){
                if(i==j){
                    dp[n-1][i][j] = grid[n-1][i];
                }else{
                    dp[n-1][i][j] = grid[n-1][i]+grid[n-1][j];
                }
            }
        }

        for(int i=n-2;i>=0;i--){
            for(int j1 =0;j1<m;j1++){
                for(int j2 = 0;j2<m;j2++){
                    int maxi =Integer.MIN_VALUE;
                    for(int dj1 = -1;dj1<=1;dj1++){
                        for(int dj2 = -1;dj2<=1;dj2++){
                            int nj1 = j1+dj1,nj2 = j2+dj2;
                            int value =0;
                            if((nj1>=0)&&(nj1<m)&&(nj2>=0)&&(nj2<m)){
                                if(j1==j2){
                                    value = grid[i][j1];
                                }else{
                                    value = grid[i][j1]+grid[i][j2];
                                }
                                value += dp[i+1][nj1][nj2];
                                maxi = Math.max(maxi,value);
                            }
                        }
                    }
                    dp[i][j1][j2] = maxi;
                }
            }
        }
        return dp[0][0][m-1];
    }





    // Space Optimization
    // TC ->O(NxMxM)x9
    // SC ->
    public int cherryP4ickup(int[][] grid) {
        int n = grid.length,m = grid[0].length;
        int dp[][] = new int[m+1][m+1];
        for(int i=0;i<m;i++){
            for(int j = 0;j<m;j++){
                if(i==j){
                    dp[i][j] = grid[n-1][i];
                }else{
                    dp[i][j] = grid[n-1][i]+grid[n-1][j];
                }
            }
        }

        for(int i=n-2;i>=0;i--){
            int temp[][] = new int[m+1][m+1];
            for(int j1 =0;j1<m;j1++){
                for(int j2 = 0;j2<m;j2++){
                    int maxi =Integer.MIN_VALUE;
                    for(int dj1 = -1;dj1<=1;dj1++){
                        for(int dj2 = -1;dj2<=1;dj2++){
                            int nj1 = j1+dj1,nj2 = j2+dj2;
                            int value =0;
                            if((nj1>=0)&&(nj1<m)&&(nj2>=0)&&(nj2<m)){
                                if(j1==j2){
                                    value = grid[i][j1];
                                }else{
                                    value = grid[i][j1]+grid[i][j2];
                                }
                                value += dp[nj1][nj2];
                                maxi = Math.max(maxi,value);
                            }
                        }
                    }
                    temp[j1][j2] = maxi;
                }
            }
            dp = temp;
        }
        return dp[0][m-1];
    }



    
}
