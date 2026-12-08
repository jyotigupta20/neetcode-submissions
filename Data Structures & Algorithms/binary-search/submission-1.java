class Solution {
    public int search(int[] nums, int target) {
        if(nums == null || nums.length == 0) {
            return -1;
        }
        int low = 0;
        int high = nums.length;

        while(low < high) {
            int mid = low + (high-low)/2;
            if(target < nums[mid]) {
                high = mid;
            } else if(target > nums[mid]) {
                low = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}
