class Solution {
    public int bitwiseComplement(int n) {
        if (n == 0 ) {
            return 1 ; 
        }
        
        long a = 1;

        while (a <= n){
            a *= 2;
        }
        return (int)((a-1) ^ n);
    }
}
