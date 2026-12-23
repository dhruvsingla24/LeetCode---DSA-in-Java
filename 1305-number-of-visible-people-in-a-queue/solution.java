class Solution {
    public int[] canSeePersonsCount(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        int n = arr.length;
        int [] res = new int[n];

        for (int i = n - 1; i >= 0; i--){
            int count = 0;
            while (! stack.isEmpty() && stack.peek() < arr[i]){
                stack.pop();
                count += 1;
            }
            res[i] = stack.isEmpty() ? count : count + 1;
            stack.push(arr[i]);
        }
        return res;
    }
}
