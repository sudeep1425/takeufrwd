package Dynamic_Programming;

public class lastStoneWeight {


    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;
        int sum =0;
        for(int i=0;i<n;i++){
            sum += stones[i];
        }
        boolean dp[] = new boolean[sum+1];
        dp[0] = true;
        if(stones[0]<=sum){
            dp[stones[0]] = true;
        }
        for(int i = 1;i<n;i++){  // the code to find the sum of subset equal to target
            boolean[] temp = new boolean[sum+1];  // so the dp table contains all the values possible 
            temp[0] = true;
            for(int j = 1;j<=sum;j++){
                boolean take = false;
                boolean untake = dp[j];
                if(stones[i]<=j){
                    take = dp[j-stones[i]];
                }
                temp[j] = take||untake; 
            }
            dp = temp;
        }
        int mini = (int)(1e9);
        for(int i= 0;i<=sum;i++){ // we check the whole last row of the dp table to get the minimum
            if(dp[i]==true){
                mini = Math.min(mini,Math.abs((sum-i)-i)); //this give minimum of sum of subset1 -subset 2
            }
        }
        return mini;
    }

}
