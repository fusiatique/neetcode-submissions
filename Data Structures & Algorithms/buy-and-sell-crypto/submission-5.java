class Solution {
    public int maxProfit(int[] prices) {
        int l = prices.length;
        if (l <= 1) return 0;
        int[] maxes = new int[l];
        maxes[l-1] = prices[l-1];
        for (int i = l-2; i >= 0; i--) {
            maxes[i] = Math.max(maxes[i+1], prices[i]);
        }
        int maxDiff = 0;
        for (int i = 0; i < l; i++) {
            if (maxes[i] - prices[i] > maxDiff) maxDiff = maxes[i]-prices[i];
        }
        return maxDiff;
    }
}
