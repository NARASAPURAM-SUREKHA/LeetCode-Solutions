class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int sum = 0,start= 0,end =0;
        int minLen =Integer.MAX_VALUE;
        for(int i =0;i<nums.length;i++){
            sum += nums[i];
            end++;
            while(sum >=target){
                minLen = Math.min(minLen,end-start);
                sum -=nums[start];
                start++;
            }
        }
        return minLen == Integer.MAX_VALUE? 0:minLen;
    }
}