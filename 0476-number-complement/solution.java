class Solution {
    public int findComplement(int num) {
        long a = 1;

        while (a <= num){
            a *= 2;
        }
        return (int)((a-1) ^ num);
    }
}
