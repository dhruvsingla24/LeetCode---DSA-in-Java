class Solution {
    public int subsetXORSum(int[] nums) {
       if (nums == null || nums.length == 0){
        return 0;
       }

       int a = 0;
       for (int XOR : nums){
            a |= XOR;
       }
       return a << (nums.length-1);
    }
}
