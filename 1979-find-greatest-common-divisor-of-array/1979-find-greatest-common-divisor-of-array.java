class Solution {
    public int findGCD(int[] nums) {
        int small;
        int large;
          Arrays.sort(nums);     
            small=nums[0];
            large=nums[nums.length-1];
              for(int i=small;i>=1;i--){
         if(small%i==0&&large%i==0){
            return i;
         }
        }
        return -1;
    }
}