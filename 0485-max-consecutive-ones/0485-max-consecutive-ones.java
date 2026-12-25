class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int count = 0;
        int max = 0;
        for(int i=0;i<n+1;i++){
            if(i==n || nums[i]==0){
                max = Math.max(max,count);
                count = 0;
            }
            else{
                count++;
            }
        }
        return max;
    }
}