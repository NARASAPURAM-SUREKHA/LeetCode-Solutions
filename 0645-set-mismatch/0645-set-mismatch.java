class Solution {
    public int[] findErrorNums(int[] nums) {
        int[] ans=new int[2];
        Arrays.sort(nums);
        int n =nums.length;
        int sum =0;
        for(int i =0;i<n;i++){
            sum +=nums[i];
            if(i>0 && nums[i] == nums[i-1]){
                ans[0]=nums[i];
            }
        }
        int total_sum = n*(n+1) /2;
        ans[1] = total_sum-(sum-ans[0]);
        return ans;
    }
}