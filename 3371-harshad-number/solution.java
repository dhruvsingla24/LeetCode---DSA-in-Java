class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int a = x;
        int sum = 0;

        while (x > 0){
            int digit = x % 10;
            sum += digit;
            x /= 10;
        }
        if (a % sum == 0){
        return sum;
        }
        return -1;
    }
}
