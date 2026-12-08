class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int out[] = new int[n - k + 1];
        int start = 0;
        int end = 0;
        Deque<Integer> deque = new LinkedList();

        while(end < n) {
            while(!deque.isEmpty() && nums[deque.getLast()] < nums[end]) {
                deque.removeLast();
            }
            deque.addLast(end);
            if(start > deque.getFirst()) {
               deque.removeFirst(); 
            }
            if(end+1 >= k) {
              out[start] = nums[deque.getFirst()]; 
              start++;
            }
            end++;
        }
        return out;
    }
}
