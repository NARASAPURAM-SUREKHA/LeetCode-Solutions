class Solution {
    public int maxArea(int[] height) {
        int low = 0, high = height.length - 1;
        int max_water=0;
        while(low < high){
            int min_height = Math.min(height[low],height[high]);
            int width=high-low;
            int water=min_height*width;
            max_water=Math.max(max_water,water);
            if(height[low] <=height[high]) low++;
            else{
                high--;
            }
        }
        return max_water;
    }
}