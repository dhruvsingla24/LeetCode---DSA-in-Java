class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double ratio = 0.0;

        for (int i = 0; i < n; i++){
            int mx = nums[i];
            int mn = nums[i];

            for (int j = i; j < n; j++){
                if (nums[j] > mx){
                    mx = nums[j];
                }
                if (nums[j] < mn){
                    mn = nums[j];
                }
                ratio += (double) mx / mn;
            }
        }
        return ratio;
    }
}
