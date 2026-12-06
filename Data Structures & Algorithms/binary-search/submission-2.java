class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length-1;
        return bs(low,high,nums,target);
    }

    private int bs(int low,int high, int[] nums, int target){
        if(low>high) return -1;
        int mid = (low+high)/2;
        if(nums[mid]==target) return mid;
        else if(nums[mid]>target) return bs(low,mid-1,nums,target);
        else return bs(mid+1,high,nums,target);
    }
}
