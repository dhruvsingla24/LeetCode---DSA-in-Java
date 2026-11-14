class Solution {
    public int totalMoney(int n) {
       int w = n / 7;
       int r = n % 7;
       return (w * (49 + 7 * w) + r * (2 * w + r + 1)) / 2 ;
    }
}
