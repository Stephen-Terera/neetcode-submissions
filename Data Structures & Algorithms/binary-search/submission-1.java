class Solution {
    public int search(int[] nums, int target) {
        int lo = 0;
        int hi = nums.length -1;

        while (lo <= hi){
            int mid = lo + (hi - lo ) /2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) lo = lo + 1;
            else hi = hi - 1;
        }
        return -1;
        
    }
}
