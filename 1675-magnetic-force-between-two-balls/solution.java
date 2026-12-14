class Solution {
    boolean check(int [] arr , int k , int dis){
            int prev = -1000000000;
            for (int i = 0; i < arr.length; i++){
                int curr = arr[i];
                if (arr[i] - prev >= dis){
                    k -= 1;
                    prev = arr[i];
                }
                if (k <= 0){
                return true;
                }
            }
            return false;
        }
    

        public int maxDistance(int[] position, int m) {
        Arrays.sort(position);

        int low = 0;
        int high = position[position.length-1];

        while (low < high){
            int mid = (low + high + 1) >> 1;
            
            boolean isPossible = check (position,m,mid);

            if (isPossible){
                low = mid;
            }
            else {
                high = mid - 1;
            }
        
        }
        return low;
    }
}
