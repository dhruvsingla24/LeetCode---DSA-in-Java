class Solution {
    public int mirrorDistance(int n) {
        long rev = 0;
        for (int x = n; x > 0; x /= 10){
            rev = rev * 10 + x % 10;
        }
        return (int)Math.abs(rev-n);
    }
}
