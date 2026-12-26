class Solution {
    public boolean validDigit(int n, int x) {
        int count = 0, digit = 0;
        while (n > 0) {
            digit = n % 10;
            if (digit == x) {
                count++;
            }
            n /= 10;
        }
        if (count >= 1 && digit != x) {
            return true;
        }
        return false;
    }
}
