class Solution {
    public boolean checkPerfectNumber(int num) {
        if (num == 1) return false;

        int sum = 1;
        int res = num/2 ;

        for (int i = 2; i < res; i++){
            if (num % i == 0){
                sum += i + num/i ;
                res = num/i ;
            }
        }
        return sum == num;
    }
}
