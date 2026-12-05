
import java.util.HashSet;

class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        int i = 0;
        int j = 0;
        long sum = 0;
        long maxSum = 0;

        HashSet<Integer> set = new HashSet<>();

        while (j < nums.length) {

            while (set.contains(nums[j])) {
                set.remove(nums[i]);
                sum -= nums[i];
                i++;
            }

            set.add(nums[j]);
            sum += nums[j];
            j++;

            if (j - i == k) {
                maxSum = Math.max(maxSum, sum);

                set.remove(nums[i]);
                sum -= nums[i];
                i++;
            }
        }

        return maxSum;
    }
}
