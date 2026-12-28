class Solution {
    public int longestOnes(int[] nums, int k) {
        int l = 0;
        int r = 0;
        int zeroCount = 0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                zeroCount++;
            }
            if(zeroCount>k){
                if(nums[l]==0){
                    zeroCount--;
                }
                l++;
            }
            r++;
        }
        return r-l;
    }
}