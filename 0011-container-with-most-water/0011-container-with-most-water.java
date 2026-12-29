class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int maxArea=0;
        int right=height.length-1;
        while(left<right){
            int width=right-left;
            int waterHeight=Math.min(height[left],height[right]);
            int area= width*waterHeight;
            maxArea=Math.max(maxArea,area);
            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxArea;
    }
}