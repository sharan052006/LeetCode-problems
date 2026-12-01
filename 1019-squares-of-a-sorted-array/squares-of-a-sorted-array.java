class Solution {
    public int[] sortedSquares(int[] nums) {
        int res[] =new int[nums.length];
        int left=0;
        int right=nums.length-1;
        int j=nums.length-1;
        while(left<=right){
            if(Math.abs(nums[left])>Math.abs(nums[right])){
                res[j]=Math.abs(nums[left]) * Math.abs(nums[left]);
                left++;
            }
            else{
                res[j]=Math.abs(nums[right]) * Math.abs(nums[right]);
                right--;
            }
            j--;
        }
        return res;
    }
}

