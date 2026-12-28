class Solution {
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int i:nums){
            sum+=i;
        }
        if(sum%2!=0) return false;
        int dp[][]=new int[nums.length][(sum/2)+1];
        for(int d[]:dp){
            Arrays.fill(d,-1);
        }
        return check(nums,0,sum/2,dp);
    }

    boolean check(int nums[],int i,int sum,int dp[][]){
        if(sum==0) return true;
        if(sum<0) return false;
        if(i==nums.length) return false;
        if(dp[i][sum]!=-1) return dp[i][sum]==0?false:true;

        boolean ans = check(nums,i+1,sum-nums[i],dp) || check(nums,i+1,sum,dp);

        dp[i][sum]= (ans)?1:0;
        return ans;
    }
}
