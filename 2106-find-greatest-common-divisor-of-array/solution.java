class Solution {
    public int findGCD(int[] nums) {
        int a = 0;
        int b = 0;
        int smallestNum = nums[a];
        int largestNum = nums[b];

        for (int i = 0 ; i < nums.length ; i++){
            if (nums[i] < smallestNum){
                smallestNum = nums[i];
            }
            if (nums[i] > largestNum){
                largestNum = nums[i];
            }
        }
        while (largestNum != 0){
            int temp = largestNum;
            largestNum = smallestNum % temp;
            smallestNum = temp;
        }
        return smallestNum;
    }
}
