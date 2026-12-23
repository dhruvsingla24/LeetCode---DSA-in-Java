class Solution {
    public int splitNum(int num) {
        String str = num + "";
        char str1[] = str.toCharArray();
        Arrays.sort(str1);

        String a = "";
        for (int i = 0; i < str1.length; i += 2) {
            a += str1[i];
        }
        String b = "";
        for (int i = 1; i < str1.length; i += 2) {
            b += str1[i];
        }
        return Integer.parseInt(a) + Integer.parseInt(b);
    }
}
