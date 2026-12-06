class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left=0;
        int right=0;
        int sum=0;
        int minlen=Integer.MAX_VALUE;
        while(right<nums.length && left<nums.length && sum<=target){
            sum+=nums[right];
            right++;
            while(left<right && left<nums.length && sum>=target){
                minlen=Math.min(minlen,right-left);
                sum-=nums[left];
                left++;
            }
        }
        if(minlen==Integer.MAX_VALUE){
            return 0;
        }
        return minlen;
    }
}