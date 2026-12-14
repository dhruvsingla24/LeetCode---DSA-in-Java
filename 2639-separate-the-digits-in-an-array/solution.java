class Solution {

    public int[] separateDigits(int[] nums) {
        int totalDigitCount = 0;

        for (int currentNumber : nums) {
            if (currentNumber == 0) {
                totalDigitCount++;
            } else {
                while (currentNumber > 0) {
                    totalDigitCount++;
                    currentNumber /= 10;
                }
            }
        }
        int[] separatedDigits = new int[totalDigitCount];
        int resultIndex = totalDigitCount - 1;

        for (int index = nums.length - 1;
             index >= 0;
             index--) {

            int currentNumber = nums[index];

            if (currentNumber == 0) {
                separatedDigits[resultIndex--] = 0;
            } else {
                while (currentNumber > 0) {
                    separatedDigits[resultIndex--] = currentNumber % 10;
                    currentNumber /= 10;
                }
            }
        }
        return separatedDigits;
    }
}
