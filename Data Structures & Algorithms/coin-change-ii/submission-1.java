class Solution {
    int count=0;
    public int change(int amount, int[] coins) {
        int dp[][]=new int[amount+1][coins.length+1];
        for(int d[]:dp){
            Arrays.fill(d,-1);
        }
        return coins(amount,coins,0,dp);
        
    }

    int coins(int amt,int[] coins,int i,int dp[][]){
        if(amt<0) return 0;
        if(amt==0){
            
            return 1;
        }
        if(i==coins.length) return 0;
        if(amt-coins[i]>=0)

        if(dp[amt][i]!=-1) return dp[amt][i]; 
        int take = coins(amt-coins[i],coins,i,dp);
        int notTake = coins(amt,coins,i+1,dp);
        return dp[amt][i]=take+notTake;
    }

}
