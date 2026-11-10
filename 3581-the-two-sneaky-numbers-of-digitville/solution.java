class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int [] answer = new int[2];
        int target = 0;
        for (int i = 0; i < nums.length ; i++){
            for (int j = i+1; j < nums.length ; j++){
                if (nums[i] == nums[j]){
                   answer[target] = nums[i];
                    target++;
                    break;
                }
            }
                if (target == 2){
                    break;
                }
                
        }
        return answer;
    }
}
