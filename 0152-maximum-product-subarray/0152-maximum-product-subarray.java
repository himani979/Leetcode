class Solution {
    public int maxProduct(int[] nums) {
        int result=nums[0];
        int maxProduct=nums[0];
        int minProduct=nums[0];
       for(int i=1;i<nums.length;i++){
       int tempMax=maxProduct;
       int tempMin=minProduct;
       maxProduct=Math.max(nums[i],Math.max(nums[i]*tempMax,nums[i]*tempMin));
       minProduct=Math.min(nums[i],Math.min(nums[i]*tempMax,nums[i]*tempMin));
       result=Math.max(result,maxProduct);

       }
       return result;
    }
}