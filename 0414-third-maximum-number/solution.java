class Solution {
    public int thirdMax(int[] nums) {
        
    long max = Long.MIN_VALUE;
    long smax = Long.MIN_VALUE;
    long thirdmax = Long.MIN_VALUE;
    for (int i = 0; i < nums.length; i++) {
        if (nums[i] > max) max = nums[i];
    }
    for (int i = 0; i < nums.length; i++) {
        if (nums[i] > smax && nums[i] != max) smax = nums[i];
    }
    for (int i = 0; i < nums.length; i++) {
        if (nums[i] > thirdmax && nums[i] != max && nums[i] != smax) thirdmax = nums[i];
    }
  if (thirdmax == Long.MIN_VALUE)
            return (int) max;
        return (int) thirdmax;
    }
}
