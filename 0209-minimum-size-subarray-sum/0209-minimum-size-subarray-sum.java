class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int sum = 0;
        int left = 0;
        int max = Integer.MAX_VALUE;
        int min = max;
        for(int i=0;i<n;i++){
            sum += nums[i];
            while(sum>=target){
                min = Math.min(min,i-left+1);
                sum -= nums[left];
                left++;
            }
            if(i==n-1 && min==max){
                return 0;
            }
        }
        return min;
    }
}