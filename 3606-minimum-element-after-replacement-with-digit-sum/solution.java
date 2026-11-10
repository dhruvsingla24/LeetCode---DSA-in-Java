class Solution {
    public int minElement(int[] nums) {
      int sum = 0;
      int minEle = Integer.MAX_VALUE;
      
    for (int i = 0; i < nums.length ; i++){

        sum = 0;
        int num = nums[i];

        while (num > 0) {
        int digit = num % 10;
        sum += digit;
        num /= 10;
    }
        if (sum < minEle){
            minEle = sum;
        }
      }  
      return minEle;
    }
}
