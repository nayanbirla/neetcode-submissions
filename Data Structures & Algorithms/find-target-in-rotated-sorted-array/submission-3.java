class Solution {
    public int search(int[] nums, int target) {
        
        int low = 0, high = nums.length-1;
        while(low<high){
           int mid = (low+high)/2;
           if(nums[mid]>nums[high]){
            low=mid+1;
           }else{
            high=mid;
           }
        }
        
        int pivot = low;

        int ans = binarySearch(0,pivot-1,nums,target);
        if(ans!=-1) return ans;
        ans = binarySearch(pivot,nums.length-1,nums,target);
        return ans;
    }

    int binarySearch(int low,int high,int nums[],int target){
        while(low<=high){
        int mid = (low+high)/2;
        if(nums[mid]==target){
           return mid;
        }else if(nums[mid]>target){
            high=mid-1;
        }else{
            low = mid+1;
        }
      }
      return -1;
    }
}


