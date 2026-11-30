class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int dp1[]=new int[nums.length];
        int dp2[]=new int[nums.length];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        int max1= count(nums,0,nums.length-1,dp1);
        int max2= count(nums,1,nums.length,dp2);
        return Math.max(max1,max2);
    }

    int count(int nums[],int i,int n,int dp[]){
        if(i>=n) return 0;
        if(dp[i]!=-1) return dp[i];
        return dp[i]=Math.max(count(nums,i+2,n,dp)+nums[i],count(nums,i+1,n,dp));
    }
}
