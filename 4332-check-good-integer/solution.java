class Solution {
    public boolean checkGoodInteger(int n) {

        int sum = 0;
        int Squaresum = 0;

        while (n>0) {
        int digit = n % 10;
        Squaresum += digit*digit;
        sum += digit;
        n /= 10;
    }

        if (Squaresum - sum >= 50){
            return true;
        }

        return false;
    }
}
