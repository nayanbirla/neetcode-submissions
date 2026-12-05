class Solution {
    public int[] productExceptSelf(int[] nums) {
        int ans[]=new int[nums.length];
        int zero=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0) zero++;
        }
        if(zero>=2){
            Arrays.fill(ans,0);
            return ans;
        }
        if(zero==1){
           int prod=1;
           for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                prod*=nums[i];
            }
           }
            for(int i=0;i<nums.length;i++){
                if(nums[i]==0){
                    ans[i]=prod;
                }else{
                    ans[i]=0;
                }
            }
            return ans;
           
        }
        int product =1;
        for(int i=0;i<nums.length;i++){
            product*=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            ans[i]=product/nums[i]; 
        }
        return ans;
    }
}  
