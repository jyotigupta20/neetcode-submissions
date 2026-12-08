class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        if(piles.length > h) {
            return -1;
        }
        int l = 1;
        int r = Arrays.stream(piles).max().getAsInt();
        int res = r;

        while (l <= r) {
            int m = (l + r) / 2;
            if(getTotalHours(m, piles) <= h) {
                res = m;
                r = m - 1;
            } else {
                l = m + 1;
            }
        }
        return res;
    }

    int getTotalHours(int currSpeed, int[] piles) {
        int total = 0;
        for(int pile : piles) {
           total +=  Math.ceil((double) pile/currSpeed);
        }
        return total;
    }
}
